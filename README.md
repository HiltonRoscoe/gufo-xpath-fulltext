# gUFO-XPath Full Text 3.0

A gUFO specification ontology. Namespace `https://hiltonroscoe.com/ns/gufo/xqft#`. Turtle prefix `xqft`.

The gate is `com.hiltonroscoe.gufo:gufo-harness`. This repository does not vendor gUFO or the gUFO shapes. `Bundled.gufoOntology()` and `Bundled.gufoShapes()` supply them. Manifest and registry terms are `https://hiltonroscoe.com/ns/gufo/coverage#`, prefix `cov`, from `com.hiltonroscoe.gufo:gufo-coverage`. Clause and coverage individuals stay in this namespace. The spine declares `cov:clauseNumber` and does not import the vocabulary. Glossary generation, content-model automata, and infoset lowering are not part of the harness. Add them here only when this specification needs them.


Name the edition here, and every corrigendum, erratum, and recommendation that is in force. Put the pinned copy in `references/`. The gate re-extracts each `.html`, `.htm`, `.xhtml`, `.xml`, and `.txt` file there and compares it with `ontology/extracted-manifest.txt` and `ontology/provisions.tsv`. Those two files are absent until the first edition is pinned. `gufo-harness-html` is already a test dependency. A PDF edition adds `com.hiltonroscoe.gufo:gufo-harness-pdf` and is not part of that comparison.


```powershell
.\ci\gate.ps1
```

The gate is the OWL 2 DL profile, HermiT consistency and coherence, gUFO SHACL, the competency catalog, and a coverage entry for every leaf. `cq/foundational-cq.ttl` is the question list. A negative is an inconsistency probe or an asserted `owl:disjointWith`. A phase passes only when all of them pass. The sibling checkout `../gufo-markup` supplies the markup import.

Definitions in the Turtle are original wording. `xqft:specQuote` is declared and unused. The pinned edition is XQuery and XPath Full Text 3.0, W3C Recommendation 24 November 2015. Full Text 1.0, 17 March 2011, is a citation and is not imported.

When the gate fails, use `skills/ontology-inconsistency-triage/`. Fix a modeling error. Stop when the specification text does not force the reading.

## Event-B

The closure document is `ontology/language.ttl` (`https://hiltonroscoe.com/ns/gufo/xqft#language`). It imports gUFO and markup. Markup has no Event-B model. Its README on main records that the middle ontology stays unrefined, and these machines do not refine a markup class.

Tokenization and full-text evaluation are events. Query-string tokenization and search-context tokenization are two developments, because they are the same event class with two after-states. Evaluation is the second event of the search development. A rejected static case disables the step. A dynamic weight, mild-not, wildcard, or host error ends evaluation in the failed phase.

Scoring stays recorded. The edition leaves the algorithm implementation-dependent. Operator combination over token positions stays recorded, because CamilleToRodin rejects `variant` and does not accept that assignment. The machines do not name XDM, XPath, XQuery, or XML classes. Those values are recorded as not imported.

The registries under `eventb/` import `https://hiltonroscoe.com/ns/gufo/eventb-coverage#`. The language module does not import that vocabulary. The Rodin job discharges the proof obligations. It is not a required check. The ontology gate is unchanged.


```
references/                    pinned edition (PDF files are gitignored)
ontology/foundational.ttl      spine. Imports gUFO and markup. No domain class in this file
ontology/foundational-abox.ttl spine examples. Language examples are in language-abox.ttl
ontology/language.ttl          full-text selections, match options, tokenization, and evaluation
ontology/language-abox.ttl     competency-question examples
ontology/alignment.ttl         markup:alignsWith rows. The property is not redeclared
ontology/references.ttl        citation records. Imports the citation vocabulary. The spine does not
ontology/token-shape.ttl       SHACL for token position and containment
ontology/clauses.ttl           leaf manifest
ontology/coverage.ttl          one Coverage- entry per leaf
ontology/extracted-manifest.txt  re-extraction of references/
ontology/provisions.tsv        requirement rows from that extraction
cq/                            competency-question catalogs the gate executes
docs/clause-map.md             clause to phase map, written before any class
eventb/query-tokenization/    query-string tokenization, Camille text
eventb/full-text-processing/  search tokenization and evaluation, Camille text
eventb/*-coverage.ttl         eventb-coverage rows. Not imported by the language module
tests are under src/test/java
skills/ontology-inconsistency-triage/
ci/gate.ps1
.github/workflows/eventb.yml  Rodin proof. Not a required check
```

Write the clause map before adding a class. Generation declares no domain class. Do not fill the empty spine with a `gufo:Kind` of `gufo:Object`. For each construct that also exists in another ontology, record import, subclass, alignment, citation, or a shared third ontology in the module comment before the axiom. Modules of this specification import one another. Do not add classes to another specification's namespace.

Each later phase is one module, one A-box, one catalog, and one gate test. A normative production is encoded, or recorded with a rationale that names an expressivity limit.
