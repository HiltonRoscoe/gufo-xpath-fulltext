package com.hiltonroscoe.gufo.xpathfulltext;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CoverageSpec;
import com.hiltonroscoe.gufo.harness.gate.CqCatalog;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.PublicationTransform;
import com.hiltonroscoe.gufo.harness.gate.ReferenceAudit;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;
import com.hiltonroscoe.gufo.harness.html.ProvisionExtractor;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.ResIterator;
import org.apache.jena.vocabulary.OWL;
import org.apache.jena.vocabulary.RDF;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Spine plus the full-text language. The spine declares no domain class.
 * The catalog {@code cq/foundational-cq.ttl} is the question list the gate runs.
 * A pinned edition in {@code references/} is re-extracted and compared with
 * {@code ontology/extracted-manifest.txt} and {@code ontology/provisions.tsv}.
 */
class FoundationalGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/xqft#";
    private static final String MARKUP = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final Pattern LEAF = Pattern.compile("isLeaf(?:\\s*>)?\\s+true");
    private static final ProvisionExtractor.Conformance CONFORMANCE =
            "iso".equals("w3c")
                    ? ProvisionExtractor.Conformance.ISO
                    : ProvisionExtractor.Conformance.RFC_2119;

    @Test
    void spinePassesTheGlobalGate() throws Exception {
        var spine = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/foundational-abox.ttl"));
        var files = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/foundational-abox.ttl"),
                ROOT.resolve("ontology/language.ttl"),
                ROOT.resolve("ontology/language-abox.ttl"),
                ROOT.resolve("ontology/alignment.ttl"));
        var recorded = new java.util.ArrayList<>(files);
        recorded.add(ROOT.resolve("ontology/references.ttl"));
        assertEquals(0, PublicationTransform.countSpecQuotes(NS + "specQuote", recorded));
        assertEquals(0, domainClassCount(spine));

        for (Path file : files) {
            String text = Files.readString(file, StandardCharsets.UTF_8);
            assertFalse(text.contains("xqft:Document"), file.toString());
            assertFalse(text.contains("owl:sameAs"), file + " uses owl:sameAs");
            assertFalse(text.contains("alignsWith a "), file + " redeclares alignsWith");
            for (String iri : List.of(
                    "https://hiltonroscoe.com/ns/gufo/coverage#",
                    "https://hiltonroscoe.com/ns/gufo/citation#",
                    "https://hiltonroscoe.com/ns/gufo/xdm#",
                    "https://hiltonroscoe.com/ns/gufo/xquery#",
                    "https://hiltonroscoe.com/ns/gufo/xpath31#",
                    "https://hiltonroscoe.com/ns/gufo/xpath-functions#",
                    "https://hiltonroscoe.com/ns/gufo/xml#",
                    "https://hiltonroscoe.com/ns/gufo/bcp47#",
                    "https://w3id.org/")) {
                assertFalse(importsExact(text, iri), file + " imports " + iri);
            }
        }
        String spineText = Files.readString(ROOT.resolve("ontology/foundational.ttl"), StandardCharsets.UTF_8);
        assertTrue(importsExact(spineText, "http://purl.org/nemo/gufo#"));
        assertTrue(importsExact(spineText, MARKUP));
        String references = Files.readString(ROOT.resolve("ontology/references.ttl"), StandardCharsets.UTF_8);
        assertTrue(importsExact(references, "https://hiltonroscoe.com/ns/gufo/citation#"));
        assertTrue(references.contains("XQuery and XPath Data Model 3.1, W3C Recommendation 21 March 2017"));
        assertTrue(references.contains("XQuery 3.1: An XML Query Language, W3C Recommendation 21 March 2017"));
        assertTrue(references.contains("XQuery and XPath Full Text 1.0, 17 March 2011"));
        int fullText10 = references.indexOf("xqft:fullText10");
        int afterFullText10 = references.indexOf("xqft:requirementsUseCases");
        assertTrue(fullText10 >= 0 && afterFullText10 > fullText10);
        assertFalse(references.substring(fullText10, afterFullText10).contains("cit:modeledBy"),
                "full text 1.0 is not a modeledBy target");

        var support = List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(MARKUP, markupFile()));
        var editionViolations = ReferenceAudit.check(NS, recorded, support);
        assertTrue(editionViolations.isEmpty(), editionViolations.toString());

        var editions = editionFiles();
        String clauses = Files.readString(ROOT.resolve("ontology/clauses.ttl"), StandardCharsets.UTF_8);
        if (LEAF.matcher(clauses).find()) {
            assertFalse(editions.isEmpty(), "a clause leaf requires a pinned edition in references/");
        }
        String manifest = editionManifest(editions);
        assertEquals(manifest, editionManifest(editions), "re-extracting the pinned edition changed the manifest");
        assertEquals(readIfExists(ROOT.resolve("ontology/extracted-manifest.txt")), manifest,
                "ontology/extracted-manifest.txt");
        String provisions = provisionsTable(editions);
        assertEquals(provisions, provisionsTable(editions), "re-extracting the pinned edition changed the provisions");
        assertEquals(readIfExists(ROOT.resolve("ontology/provisions.tsv")), provisions,
                "ontology/provisions.tsv");

        var catalog = ROOT.resolve("cq/foundational-cq.ttl");
        var cqs = CqCatalog.read(catalog);
        var ids = cqs.stream().map(CqSpec::id).toList();
        assertTrue(ids.contains("imports-gufo"), ids.toString());
        assertTrue(ids.contains("imports-markup"), ids.toString());
        var openWorld = cqs.stream().filter(CqSpec::openWorldNegative).map(CqSpec::id).toList();
        assertTrue(openWorld.isEmpty(), "open-world negative does not count: " + openWorld);

        var coverage = new CoverageSpec(
                ROOT.resolve("ontology/clauses.ttl"),
                ROOT.resolve("ontology/coverage.ttl"),
                null, null, null,
                ROOT.resolve("ontology/provisions.tsv"));
        var gate = new Gate(NS, files, support,
                List.of(Bundled.gufoShapes(), ROOT.resolve("ontology/token-shape.ttl")),
                cqs, coverage);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }

    private static boolean importsExact(String text, String iri) {
        String needle = "<" + iri + ">";
        int from = 0;
        while (true) {
            int imports = text.indexOf("owl:imports", from);
            if (imports < 0) {
                return false;
            }
            int end = text.indexOf(';', imports);
            if (end < 0) {
                end = text.length();
            }
            if (text.substring(imports, end).contains(needle)) {
                return true;
            }
            from = end + 1;
        }
    }

    private static Path markupFile() {
        Path markup = ROOT.resolve("..").resolve("gufo-markup").resolve("ontology").resolve("foundational.ttl")
                .normalize();
        assertTrue(Files.isRegularFile(markup),
                "sibling ontology is required and was not found: " + markup);
        return markup;
    }

    private static int domainClassCount(List<Path> files) {
        int count = 0;
        for (Path file : files) {
            Model model = ModelFactory.createDefaultModel();
            model.read(file.toUri().toString(), "TTL");
            ResIterator classes = model.listSubjectsWithProperty(RDF.type, OWL.Class);
            while (classes.hasNext()) {
                var resource = classes.next();
                if (resource.isURIResource() && resource.getURI().startsWith(NS)) {
                    count++;
                }
            }
        }
        return count;
    }

    private static List<Path> editionFiles() throws Exception {
        Path references = ROOT.resolve("references");
        if (!Files.isDirectory(references)) {
            return List.of();
        }
        try (var walk = Files.walk(references)) {
            return walk.filter(Files::isRegularFile)
                    .filter(FoundationalGateTest::isEdition)
                    .sorted()
                    .toList();
        }
    }

    private static boolean isEdition(Path file) {
        String name = file.getFileName().toString().toLowerCase(Locale.ROOT);
        return name.endsWith(".html")
                || name.endsWith(".htm")
                || name.endsWith(".xhtml")
                || name.endsWith(".xml")
                || name.endsWith(".txt");
    }

    private static String editionManifest(List<Path> editions) throws Exception {
        var out = new StringBuilder();
        for (Path file : editions) {
            var manifest = extract(file);
            out.append("FILE ").append(ROOT.relativize(file).toString().replace('\\', '/')).append('\n');
            out.append("SECTIONS\n");
            for (var section : manifest.sections()) {
                out.append(section.id()).append('\t')
                        .append(section.parentId() == null ? "" : section.parentId()).append('\t')
                        .append(oneLine(section.title())).append('\n');
            }
            out.append("PRODUCTIONS\n");
            for (var production : manifest.productions()) {
                out.append(production.id()).append('\t')
                        .append(production.name()).append('\t')
                        .append(production.sectionId()).append('\n');
            }
            out.append("PROVISIONS\n");
            out.append(ProvisionExtractor.requirementsTable(manifest));
        }
        return out.toString();
    }

    private static String provisionsTable(List<Path> editions) throws Exception {
        var out = new StringBuilder();
        for (Path file : editions) {
            out.append(ProvisionExtractor.requirementsTable(extract(file)));
        }
        return out.toString();
    }

    private static ProvisionExtractor.Manifest extract(Path file) throws Exception {
        String text = Files.readString(file, StandardCharsets.UTF_8);
        String name = file.getFileName().toString().toLowerCase(Locale.ROOT);
        if (name.endsWith(".txt")) {
            return ProvisionExtractor.extractText(text, CONFORMANCE);
        }
        return ProvisionExtractor.extractHtml(text, CONFORMANCE);
    }

    private static String oneLine(String text) {
        return text.replace('\t', ' ').replace('\n', ' ').replace('\r', ' ');
    }

    private static String readIfExists(Path file) throws Exception {
        if (!Files.isRegularFile(file)) {
            return "";
        }
        return Files.readString(file, StandardCharsets.UTF_8);
    }
}
