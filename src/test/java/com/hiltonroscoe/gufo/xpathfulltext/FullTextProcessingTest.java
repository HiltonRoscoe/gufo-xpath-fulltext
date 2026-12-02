package com.hiltonroscoe.gufo.xpathfulltext;

import com.hiltonroscoe.gufo.harness.eventb.CamilleProject;
import com.hiltonroscoe.gufo.harness.eventb.EventBText;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilderFactory;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Query-string tokenization and search evaluation are two developments.
 * Camille text is the source. The test generates each Rodin save.
 * {@link EventBText} checks the coverage-row guards and actions.
 * The state walks check that a rejected static case disables the step
 * and that a dynamic fault raises the flag only in the failed phase.
 */
class FullTextProcessingTest {

    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final String VOCABULARY = "https://hiltonroscoe.com/ns/gufo/eventb-coverage#";
    private static final String LANGUAGE = "https://hiltonroscoe.com/ns/gufo/xqft#language";
    private static Path queryProject;
    private static Path searchProject;

    @BeforeAll
    static void translateCamille() throws Exception {
        queryProject = CamilleProject.generate(ROOT.resolve("eventb/query-tokenization"));
        searchProject = CamilleProject.generate(ROOT.resolve("eventb/full-text-processing"));
    }

    @Test
    void languageModuleDoesNotImportTheEventBVocabulary() throws Exception {
        try (Stream<Path> files = Files.list(ROOT.resolve("ontology"))) {
            List<Path> turtle = files.filter(path -> path.getFileName().toString().endsWith(".ttl")).toList();
            assertFalse(turtle.isEmpty());
            for (Path file : turtle) {
                String text = Files.readString(file, StandardCharsets.UTF_8);
                assertFalse(text.contains(VOCABULARY), file + " names the Event-B coverage vocabulary");
                assertFalse(text.contains("eventb/"), file + " points at the Event-B directory");
            }
        }
    }

    @Test
    void coverageRowsMatchTheRodinComponents() throws Exception {
        String queryRegistry = Files.readString(
                ROOT.resolve("eventb/query-tokenization-coverage.ttl"), StandardCharsets.UTF_8);
        String searchRegistry = Files.readString(
                ROOT.resolve("eventb/full-text-processing-coverage.ttl"), StandardCharsets.UTF_8);
        for (String registry : List.of(queryRegistry, searchRegistry)) {
            assertTrue(registry.contains("owl:imports <" + VOCABULARY + ">"));
            assertFalse(registry.contains("owl:imports <" + LANGUAGE + ">"));
            assertFalse(registry.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xqft#>"));
        }

        Set<String> queryIds = EventBText.check(queryProject, queryRegistry, "xqft:EventB-");
        for (String id : List.of(
                "xqft:EventB-query-token",
                "xqft:EventB-query-tokenize",
                "xqft:EventB-query-tokenize-allowed",
                "xqft:EventB-query-glue")) {
            assertTrue(queryIds.contains(id), id);
        }

        Set<String> searchIds = EventBText.check(searchProject, searchRegistry, "xqft:EventB-");
        for (String id : List.of(
                "xqft:EventB-processor",
                "xqft:EventB-tokenize",
                "xqft:EventB-evaluate",
                "xqft:EventB-evaluate-ok",
                "xqft:EventB-evaluate-weight",
                "xqft:EventB-evaluate-mildNot",
                "xqft:EventB-evaluate-wildcard",
                "xqft:EventB-evaluate-host",
                "xqft:EventB-glue",
                "xqft:EventB-scoring",
                "xqft:EventB-xdm-values")) {
            assertTrue(searchIds.contains(id), id);
        }
    }

    @Test
    void illFormedEventBIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> EventBText.parsePredicate("phase\u2208"));
        assertThrows(IllegalArgumentException.class, () -> EventBText.parseAssignment("phase \u2254"));
        assertThrows(IllegalArgumentException.class, () -> EventBText.checkFragment("Broken.buc", """
                <?xml version="1.0" encoding="UTF-8"?>
                <org.eventb.core.contextFile version="3" org.eventb.core.configuration="org.eventb.core.fwd">
                  <org.eventb.core.carrierSet name="Phase" org.eventb.core.identifier="Phase"/>
                  <org.eventb.core.constant name="idle" org.eventb.core.identifier="idle"/>
                  <org.eventb.core.axiom name="bad" org.eventb.core.label="bad"
                      org.eventb.core.predicate="idle\u2208Nope" org.eventb.core.theorem="false"/>
                </org.eventb.core.contextFile>
                """));
    }

    @Test
    void rejectedStaticCaseDisablesQueryTokenization() throws Exception {
        Map<String, ElementSpec> concrete = components(queryProject.resolve("QueryTokenization_ready.bum"));
        assertEquals("phase=queryTokenized\u21d4queryTokensReady=TRUE", concrete.get("glue").predicate);
        State start = apply(new State(null, false), concrete.get("INITIALISATION").actions);
        assertEquals(new State("idle", false), start);

        Set<State> seen = new LinkedHashSet<>();
        ArrayDeque<State> pending = new ArrayDeque<>();
        pending.add(start);
        while (!pending.isEmpty()) {
            State state = pending.remove();
            if (!seen.add(state)) {
                continue;
            }
            assertTrue(queryGlue(state), state.toString());
            if (enabled(concrete.get("tokenize"), state)) {
                pending.add(apply(state, concrete.get("tokenize").actions));
            }
        }
        assertEquals(Set.of(new State("idle", false), new State("queryTokenized", true)), seen);
        assertFalse(enabled(concrete.get("tokenize"), new State("queryTokenized", true)));
        assertEquals("tokenize", concrete.get("tokenize").refines);
    }

    @Test
    void dynamicFaultFailsTheMatch() throws Exception {
        Map<String, ElementSpec> concrete = components(searchProject.resolve("SearchEvaluation_errors.bum"));
        assertEquals("phase=failed\u21d4errorRaised=TRUE", concrete.get("glue").predicate);
        State start = apply(new State(null, false), concrete.get("INITIALISATION").actions);
        assertEquals(new State("queryTokenized", false), start);

        List<String> events = List.of(
                "tokenize", "evaluate_ok", "evaluate_weight", "evaluate_mildNot",
                "evaluate_wildcard", "evaluate_host");
        Set<State> seen = new LinkedHashSet<>();
        ArrayDeque<State> pending = new ArrayDeque<>();
        pending.add(start);
        while (!pending.isEmpty()) {
            State state = pending.remove();
            if (!seen.add(state)) {
                continue;
            }
            assertTrue(searchGlue(state), state.toString());
            for (String event : events) {
                if (!enabled(concrete.get(event), state)) {
                    continue;
                }
                pending.add(apply(state, concrete.get(event).actions));
            }
        }
        assertEquals(Set.of(
                new State("queryTokenized", false),
                new State("itemTokenized", false),
                new State("matched", false),
                new State("failed", true)), seen);
        assertFalse(enabled(concrete.get("tokenize"), new State("itemTokenized", false)));
        assertFalse(enabled(concrete.get("evaluate_ok"), new State("failed", true)));
        assertFalse(enabled(concrete.get("evaluate_weight"), new State("matched", false)));
        assertTrue(enabled(concrete.get("evaluate_ok"), new State("itemTokenized", false)));
        assertTrue(enabled(concrete.get("evaluate_host"), new State("itemTokenized", false)));

        Map<String, ElementSpec> abs = components(searchProject.resolve("SearchEvaluation.bum"));
        Set<String> after = new LinkedHashSet<>();
        for (State next : applyNondeterministic(new State("itemTokenized", false), abs.get("evaluate").actions)) {
            after.add(next.phase);
        }
        assertEquals(Set.of("matched", "failed"), after);
        assertEquals("itemTokenized",
                apply(new State("queryTokenized", false), abs.get("tokenize").actions).phase);
        assertFalse(enabled(abs.get("evaluate"), new State("queryTokenized", false)));
    }

    private static boolean queryGlue(State state) {
        return state.phase.equals("queryTokenized") == state.flag;
    }

    private static boolean searchGlue(State state) {
        return state.phase.equals("failed") == state.flag;
    }

    private static boolean enabled(ElementSpec event, State state) {
        for (String guard : event.guards) {
            if (guard.startsWith("phase=")) {
                if (!state.phase.equals(guard.substring("phase=".length()))) {
                    return false;
                }
            } else if (guard.contains("\u2208") || guard.startsWith("staticCase=") || guard.startsWith("fault=")) {
                continue;
            } else {
                throw new AssertionError("unparsed guard " + guard);
            }
        }
        return true;
    }

    private static State apply(State state, List<String> actions) {
        List<State> next = applyNondeterministic(state, actions);
        assertEquals(1, next.size(), actions.toString());
        return next.get(0);
    }

    private static List<State> applyNondeterministic(State state, List<String> actions) {
        List<State> states = List.of(state);
        for (String action : actions) {
            List<State> next = new ArrayList<>();
            for (State current : states) {
                next.addAll(assign(current, action));
            }
            states = next;
        }
        return states;
    }

    private static List<State> assign(State state, String action) {
        if (action.startsWith("phase \u2254 ")) {
            return List.of(new State(action.substring("phase \u2254 ".length()), state.flag));
        }
        if (action.startsWith("phase:\u2208{") && action.endsWith("}")) {
            String inner = action.substring("phase:\u2208{".length(), action.length() - 1);
            List<State> next = new ArrayList<>();
            for (String phase : inner.split(",")) {
                next.add(new State(phase, state.flag));
            }
            return next;
        }
        if (action.equals("queryTokensReady \u2254 FALSE") || action.equals("errorRaised \u2254 FALSE")) {
            return List.of(new State(state.phase, false));
        }
        if (action.equals("queryTokensReady \u2254 TRUE") || action.equals("errorRaised \u2254 TRUE")) {
            return List.of(new State(state.phase, true));
        }
        throw new AssertionError("unparsed action " + action);
    }

    private static Map<String, ElementSpec> components(Path file) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(false);
        Document document = factory.newDocumentBuilder().parse(file.toFile());
        Map<String, ElementSpec> specs = new LinkedHashMap<>();
        collect(document.getDocumentElement(), specs);
        return specs;
    }

    private static void collect(Element element, Map<String, ElementSpec> specs) {
        String label = element.getAttribute("org.eventb.core.label");
        String identifier = element.getAttribute("org.eventb.core.identifier");
        String name = !label.isBlank() ? label : identifier;
        if (!name.isBlank() && element.hasAttribute("org.eventb.core.predicate")) {
            specs.put(name, new ElementSpec(
                    element.getAttribute("org.eventb.core.predicate"), List.of(), List.of(), ""));
        } else if (!name.isBlank() && (element.getTagName().endsWith(".event")
                || element.getTagName().endsWith(".carrierSet")
                || element.getTagName().endsWith(".variable"))) {
            specs.put(name, eventSpec(element));
        }
        NodeList children = element.getChildNodes();
        for (int i = 0; i < children.getLength(); i++) {
            Node child = children.item(i);
            if (child instanceof Element nested) {
                collect(nested, specs);
            }
        }
    }

    private static ElementSpec eventSpec(Element event) {
        List<String> guards = new ArrayList<>();
        List<String> actions = new ArrayList<>();
        String refines = "";
        NodeList children = event.getChildNodes();
        for (int i = 0; i < children.getLength(); i++) {
            Node child = children.item(i);
            if (!(child instanceof Element nested)) {
                continue;
            }
            if (nested.getTagName().endsWith(".guard")) {
                guards.add(nested.getAttribute("org.eventb.core.predicate"));
            } else if (nested.getTagName().endsWith(".action")) {
                actions.add(nested.getAttribute("org.eventb.core.assignment"));
            } else if (nested.getTagName().endsWith(".refinesEvent")) {
                refines = nested.getAttribute("org.eventb.core.target");
            }
        }
        return new ElementSpec("", guards, actions, refines);
    }

    private record State(String phase, boolean flag) {
    }

    private record ElementSpec(String predicate, List<String> guards, List<String> actions, String refines) {
    }
}
