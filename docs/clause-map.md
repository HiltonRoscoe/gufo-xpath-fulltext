# Clause map

Pin: XQuery and XPath Full Text 3.0, W3C Recommendation 24 November 2015,
<https://www.w3.org/TR/2015/REC-xpath-full-text-30-20151124/>.
Namespace `https://hiltonroscoe.com/ns/gufo/xqft#`. Prefix `xqft`.

This map is the decision record. The axioms in `ontology/language.ttl` follow it.

## Edition test

The cited edition is the bibliographic entry. The same edition is an import only when no owner axiom is false.

| Cited edition | Modeled edition | Decision |
| --- | --- | --- |
| XQuery and XPath Data Model (XDM) 3.0, 08 April 2014 | XQuery and XPath Data Model 3.1, W3C Recommendation 21 March 2017, pin 0347265648c9e1944aefffd180132b10e2f08540 | Citation. Not imported. No node, item, sequence, or atomic-value class. |
| XQuery 3.0: An XML Query Language, 08 April 2014 | XQuery 3.1: An XML Query Language, W3C Recommendation 21 March 2017, pin c99fe3e18f7c6c388a0f9e24cd2f240938327009 | Citation. Not imported. False of `xqft:FullTextStaticContext`: `xquery31:XQueryStaticContext` carries every XPath 3.1 static component plus boundary space, construction, ordering, empty order, and copy-namespaces. False of `xqft:FullTextEvaluation`: `xquery31:QueryRun` obtains one sequence. |
| XML Path Language (XPath) 3.0, 08 April 2014 | XML Path Language (XPath) 3.1, W3C Recommendation 21 March 2017 | Citation. Not imported. These axioms of `xpath31:StaticContext` hold of `xqft:FullTextStaticContext`: skos:definition, 'The information available while an expression is analyzed, before it is evaluated,' and the disjointness axioms with `xpath31:DynamicContext`, `xpath31:Focus`, `xpath31:CompatibilityMode`, and `xpath31:StaticBaseUri`. The modeled edition is XPath 3.1, 21 March 2017. The cited static context is the XPath 3.0 context of 08 April 2014 plus full-text match options. That edition difference is why it is not a subclass and not an import. False of `xqft:FullTextContainsExpression`: `xpath31:Expression`, skos:definition, the sentence 'An XPath 3.1 expression.' A contains expression extends XPath 3.0 of 08 April 2014. The sentence 'Its value is one sequence' holds. Section 2.2.1 returns a Boolean, and section 2.1 returns that Boolean as the XDM value after AllMatches is converted. False of `xqft:FullTextEvaluation`: `xpath31:Evaluation` obtains one sequence. |
| XQuery and XPath Functions and Operators 3.0, 08 April 2014 | XPath and XQuery Functions and Operators 3.1, W3C Recommendation 21 March 2017 | Citation. Not imported. The fts: description functions are not that library. |
| XML, edition implementation-defined by XQuery 3.0 | XML 1.0 (Fifth Edition, 26 November 2008) | Citation. Not imported. False of `xqft:FullTextContainsExpression`: `xml1:Element` is a tagged node with exactly one element type. |
| BCP 47, which leads to RFC 4646 and RFC 4647 and replaces RFC 3066 | RFC 5646 (September 2009) and RFC 4647 (September 2006) | Citation. Not imported. Not a subclass. False of `xqft:LanguageIdentifier`: `bcp47:LanguageTag` is equivalent to the union of `bcp47:Langtag`, `bcp47:PrivateUseTag`, and `bcp47:GrandfatheredTag`. Section 3.4.1 leaves the valid identifier set implementation-defined, so that closed union is false. The optional extlang slot on `bcp47:Langtag` is not a false axiom. The citation leads to RFC 4646. The modeled documents are RFC 5646 (September 2009) and RFC 4647 (September 2006). |
| XQuery and XPath Full Text 1.0, 17 March 2011 | none | Earlier edition. Citation. Not imported. |
| XQuery and XPath Full Text 3.0 Requirements and Use Cases, 12 March 2015 | none | Requirements and use cases. Citation, not the language. |
| XQueryX 3.0, 08 April 2014 | none | XML spelling. Alignment with `xml1:Element`, not a second ontology. |

No clause was stopped. Every false owner axiom used above is named.

## Sections

| Section id | Heading | Decision |
| --- | --- | --- |
| `xquery-and-xpath-full-text-3-0` | XQuery and XPath Full Text 3.0 | parent:  |
| `w3c-recommendation-24-november-2015` | W3C Recommendation 24 November 2015 | encoded: FullTextRecommendation |
| `abstract` | Abstract | recorded: This section identifies the publication or its status. The recommendation is xqft:FullTextRecommendation. The earlier edition of 17 March 2011 is a citation, not an import. |
| `status-of-this-document` | Status of this Document | recorded: This section identifies the publication or its status. The recommendation is xqft:FullTextRecommendation. The earlier edition of 17 March 2011 is a citation, not an import. |
| `w3c_process_revision` | Table of Contents | parent:  |
| `appendices` | Appendices | recorded: This section identifies the publication or its status. The recommendation is xqft:FullTextRecommendation. The earlier edition of 17 March 2011 is a citation, not an import. |
| `1-introduction` | 1 Introduction | parent:  |
| `1-1-full-text-search-and-xml` | 1.1 Full-Text Search and XML | encoded: Tokenization |
| `dt-implementation-dependent` | 1.2 Organization of this document | recorded: The section is a map of the document. It states no construct. |
| `1-3-a-word-about-namespaces` | 1.3 A word about namespaces | encoded: PredeclaredPrefix |
| `2-full-text-extensions-to-xquery-and-xpath` | 2 Full-Text Extensions to XQuery and XPath | parent:  |
| `2-1-processing-model` | 2.1 Processing Model | encoded: FullTextProcessor, Tokenization, FullTextEvaluation |
| `dt-search-context` | 2.2 Full-Text Contains Expression | parent:  |
| `noid_d3e686.doc-xquery30-ComparisonExpr` | 2.2.1 Description | encoded: FullTextContainsExpression |
| `doc-xquery30-FTContainsExpr` | 2.2.2 Examples | recorded: The section illustrates a construct already named by a class. An illustrative query is not a second construct. |
| `2-3-score-variables` | 2.3 Score Variables | parent:  |
| `doc-xquery30-LetBinding` | 2.3.1 Using Weights Within a Scored FTContainsExpr | encoded: DefaultWeight, ScoreVariable |
| `WeightDeclarationsDef` | 2.4 Extensions to the Static Context | encoded: FullTextStaticContext |
| `doc-xquery30-FTOptionDecl` | 3 Full-Text Selections | parent:  |
| `doc-xquery30-FTSelection` | 3.1 Primary Full-Text Selections | parent:  |
| `dt-ftprimary` | 3.1.1 Weights | encoded: Weight, WeightMagnitudeConstraint |
| `doc-xquery30-FTWeight` | 3.2 Search Tokens and Phrases | encoded: WordsSelection, AnyAllMode, AnyMode, AllMode, AnyWordMode, AllWordsMode, PhraseMode, Phrase, QueryToken |
| `doc-xquery30-FTAnyallOption` | 3.3 Cardinality Selection | encoded: CardinalitySelection |
| `dt-cardinality-selection` | 3.4 Match Options | parent:  |
| `dt-match-option-order` | 3.4.1 Language Option | encoded: LanguageOption, LanguageIdentifier |
| `dt-ftlanguageoption` | 3.4.2 Wildcard Option | encoded: WildcardOption |
| `dt-ftwildcardoption` | 3.4.3 Thesaurus Option | encoded: ThesaurusOption |
| `dt-ftthesaurusoption` | 3.4.4 Stemming Option | encoded: StemOption |
| `dt-ftstemoption` | 3.4.5 Case Option | encoded: CaseOption |
| `dt-ftcaseoption` | 3.4.6 Diacritics Option | encoded: DiacriticsOption |
| `dt-ftdiacriticsoption` | 3.4.7 Stop Word Option | encoded: StopWordOption |
| `dt-ftstopwordoption` | 3.4.8 Extension Option | encoded: ExtensionOption |
| `doc-xquery30-FTExtensionOption` | 3.5 Logical Full-Text Operators | parent:  |
| `doc-xquery30-FTUnaryNot` | 3.5.1 Or-Selection | encoded: OrSelection |
| `dt-or-selection` | 3.5.2 And-Selection | encoded: AndSelection |
| `dt-and-selection` | 3.5.3 Mild-Not Selection | encoded: MildNotSelection |
| `dt-mild-not-selection` | 3.5.4 Not-Selection | encoded: NotSelection |
| `dt-unary-not-selection` | 3.6 Positional Filters | parent:  |
| `dt-ftposfilter` | 3.6.1 Ordered Selection | encoded: OrderedSelection |
| `dt-ordered-selection` | 3.6.2 Window Selection | encoded: WindowSelection |
| `dt-window-selection` | 3.6.3 Distance Selection | encoded: DistanceSelection |
| `dt-distance-selection` | 3.6.4 Scope Selection | encoded: ScopeSelection |
| `dt-scope-selection` | 3.6.5 Anchoring Selection | encoded: AnchoringSelection |
| `dt-anchoring-selection` | 3.7 Ignore Option | encoded: IgnoreOption |
| `IgnoredNodesDef` | 3.8 Extension Selections | encoded: ExtensionSelection |
| `doc-xquery30-PragmaContents` | 4 Semantics | parent:  |
| `4-1-tokenization` | 4.1 Tokenization | encoded: Tokenization, TokenizedSpan, FullTextUnit, Token, Sentence, Paragraph |
| `TokenizationDef` | 4.1.1 Examples | recorded: The section illustrates a construct already named by a class. An illustrative query is not a second construct. |
| `1005` | 4.1.2 Representations of Tokenized Text and Matching | recorded: The section gives an XML spelling of tokens or of AllMatches. The spelled individuals are xqft:Token, xqft:AllMatches, and xqft:Match. The spelling is not a second class, and it is not a subclass of xml1:Element. |
| `TokenInfoDef` | 4.2 Evaluation of FTSelections | parent:  |
| `4-2-1-allmatches` | 4.2.1 AllMatches | parent:  |
| `4-2-1-1-formal-model` | 4.2.1.1 Formal Model | encoded: AllMatches, Match, StringInclude, StringExclude |
| `StringExcludeDef` | 4.2.1.2 Examples | recorded: The section illustrates a construct already named by a class. An illustrative query is not a second construct. |
| `4-2-1-3-xml-representation` | 4.2.1.3 XML representation | recorded: The section states the fts:evaluate recursion or an Apply function over token positions. An unbounded walk of token positions is not an OWL cardinality restriction and not a fixed-depth SHACL shape. The recommendation... |
| `4-2-2-xml-representation` | 4.2.2 XML Representation | recorded: The section states the fts:evaluate recursion or an Apply function over token positions. An unbounded walk of token positions is not an OWL cardinality restriction and not a fixed-depth SHACL shape. The recommendation... |
| `4-2-3-the-evaluate-function` | 4.2.3 The  evaluate  function | recorded: The section states the fts:evaluate recursion or an Apply function over token positions. An unbounded walk of token positions is not an OWL cardinality restriction and not a fixed-depth SHACL shape. The recommendation... |
| `4-2-4-ftwords` | 4.2.4 FTWords | recorded: The section states the fts:evaluate recursion or an Apply function over token positions. An unbounded walk of token positions is not an OWL cardinality restriction and not a fixed-depth SHACL shape. The recommendation... |
| `4-2-5-match-options-semantics` | 4.2.5 Match Options Semantics | parent:  |
| `4-2-5-1-types` | 4.2.5.1 Types | recorded: The section states the fts:evaluate recursion or an Apply function over token positions. An unbounded walk of token positions is not an OWL cardinality restriction and not a fixed-depth SHACL shape. The recommendation... |
| `4-2-5-2-high-level-semantics` | 4.2.5.2 High-Level Semantics | recorded: The section states the fts:evaluate recursion or an Apply function over token positions. An unbounded walk of token positions is not an OWL cardinality restriction and not a fixed-depth SHACL shape. The recommendation... |
| `4-2-5-3-formal-semantics-functions` | 4.2.5.3 Formal Semantics Functions | recorded: The section states the fts:evaluate recursion or an Apply function over token positions. An unbounded walk of token positions is not an OWL cardinality restriction and not a fixed-depth SHACL shape. The recommendation... |
| `4-2-5-4-ftcaseoption` | 4.2.5.4 FTCaseOption | recorded: The section states the fts:evaluate recursion or an Apply function over token positions. An unbounded walk of token positions is not an OWL cardinality restriction and not a fixed-depth SHACL shape. The recommendation... |
| `4-2-5-5-ftdiacriticsoption` | 4.2.5.5 FTDiacriticsOption | recorded: The section states the fts:evaluate recursion or an Apply function over token positions. An unbounded walk of token positions is not an OWL cardinality restriction and not a fixed-depth SHACL shape. The recommendation... |
| `4-2-5-6-ftstemoption` | 4.2.5.6 FTStemOption | recorded: The section states the fts:evaluate recursion or an Apply function over token positions. An unbounded walk of token positions is not an OWL cardinality restriction and not a fixed-depth SHACL shape. The recommendation... |
| `4-2-5-7-ftthesaurusoption` | 4.2.5.7 FTThesaurusOption | recorded: The section states the fts:evaluate recursion or an Apply function over token positions. An unbounded walk of token positions is not an OWL cardinality restriction and not a fixed-depth SHACL shape. The recommendation... |
| `4-2-5-8-ftstopwordoption` | 4.2.5.8 FTStopWordOption | recorded: The section states the fts:evaluate recursion or an Apply function over token positions. An unbounded walk of token positions is not an OWL cardinality restriction and not a fixed-depth SHACL shape. The recommendation... |
| `4-2-5-9-ftlanguageoption` | 4.2.5.9 FTLanguageOption | recorded: The section states the fts:evaluate recursion or an Apply function over token positions. An unbounded walk of token positions is not an OWL cardinality restriction and not a fixed-depth SHACL shape. The recommendation... |
| `4-2-5-10-ftwildcardoption` | 4.2.5.10 FTWildCardOption | recorded: The section states the fts:evaluate recursion or an Apply function over token positions. An unbounded walk of token positions is not an OWL cardinality restriction and not a fixed-depth SHACL shape. The recommendation... |
| `4-2-6-full-text-operators-semantics` | 4.2.6 Full-Text Operators Semantics | parent:  |
| `4-2-6-1-ftor` | 4.2.6.1 FTOr | recorded: The section states the fts:evaluate recursion or an Apply function over token positions. An unbounded walk of token positions is not an OWL cardinality restriction and not a fixed-depth SHACL shape. The recommendation... |
| `4-2-6-2-ftand` | 4.2.6.2 FTAnd | recorded: The section states the fts:evaluate recursion or an Apply function over token positions. An unbounded walk of token positions is not an OWL cardinality restriction and not a fixed-depth SHACL shape. The recommendation... |
| `4-2-6-3-ftunarynot` | 4.2.6.3 FTUnaryNot | recorded: The section states the fts:evaluate recursion or an Apply function over token positions. An unbounded walk of token positions is not an OWL cardinality restriction and not a fixed-depth SHACL shape. The recommendation... |
| `4-2-6-4-ftmildnot` | 4.2.6.4 FTMildNot | recorded: The section states the fts:evaluate recursion or an Apply function over token positions. An unbounded walk of token positions is not an OWL cardinality restriction and not a fixed-depth SHACL shape. The recommendation... |
| `4-2-6-5-ftorder` | 4.2.6.5 FTOrder | recorded: The section states the fts:evaluate recursion or an Apply function over token positions. An unbounded walk of token positions is not an OWL cardinality restriction and not a fixed-depth SHACL shape. The recommendation... |
| `4-2-6-6-ftscope` | 4.2.6.6 FTScope | recorded: The section states the fts:evaluate recursion or an Apply function over token positions. An unbounded walk of token positions is not an OWL cardinality restriction and not a fixed-depth SHACL shape. The recommendation... |
| `4-2-6-7-ftcontent` | 4.2.6.7 FTContent | recorded: The section states the fts:evaluate recursion or an Apply function over token positions. An unbounded walk of token positions is not an OWL cardinality restriction and not a fixed-depth SHACL shape. The recommendation... |
| `4-2-6-8-ftwindow` | 4.2.6.8 FTWindow | recorded: The section states the fts:evaluate recursion or an Apply function over token positions. An unbounded walk of token positions is not an OWL cardinality restriction and not a fixed-depth SHACL shape. The recommendation... |
| `4-2-6-9-ftdistance` | 4.2.6.9 FTDistance | recorded: The section states the fts:evaluate recursion or an Apply function over token positions. An unbounded walk of token positions is not an OWL cardinality restriction and not a fixed-depth SHACL shape. The recommendation... |
| `4-2-6-10-fttimes` | 4.2.6.10 FTTimes | recorded: The section states the fts:evaluate recursion or an Apply function over token positions. An unbounded walk of token positions is not an OWL cardinality restriction and not a fixed-depth SHACL shape. The recommendation... |
| `4-3-ftcontainsexpr` | 4.3 FTContainsExpr | encoded: FullTextContainsExpression |
| `4-4-scoring` | 4.4 Scoring | encoded: Scoring |
| `4-5-example` | 4.5 Example | recorded: The section illustrates a construct already named by a class. An illustrative query is not a second construct. |
| `5-conformance` | 5 Conformance | encoded: FullTextProcessor, MinimalConformance |
| `should` | 5.1 Minimal Conformance | encoded: MinimalConformance |
| `5-2-optional-features` | 5.2 Optional Features | parent:  |
| `5-2-1-ftmildnot-operator` | 5.2.1 FTMildNot Operator | encoded: MildNotFeature |
| `5-2-2-ftunarynot-operator` | 5.2.2 FTUnaryNot Operator | encoded: UnaryNotFeature |
| `id-Negation-Restriction-2` | 5.2.3 FTUnit and FTBigUnit | encoded: FullTextUnit, FullTextBigUnit, UnitFeature |
| `5-2-4-ftorder-operator` | 5.2.4 FTOrder Operator | encoded: OrderFeature |
| `id-Order-Operator-Restriction` | 5.2.5 FTScope Operator | encoded: ScopeFeature |
| `5-2-6-ftwindow-operator` | 5.2.6 FTWindow Operator | encoded: WindowFeature |
| `id-Window-Operator-Restriction` | 5.2.7 FTDistance Operator | encoded: DistanceFeature |
| `id-Distance-Operator-Restriction` | 5.2.8 FTTimes Operator | encoded: TimesFeature |
| `5-2-9-ftcontent-operator` | 5.2.9 FTContent Operator | encoded: ContentFeature |
| `5-2-10-ftcaseoption` | 5.2.10 FTCaseOption | encoded: CaseFeature |
| `5-2-11-ftstopwordoption` | 5.2.11 FTStopWordOption | encoded: StopWordFeature |
| `5-2-12-ftlanguageoption` | 5.2.12 FTLanguageOption | encoded: LanguageFeature |
| `id-Single-Language-Restriction` | 5.2.13 FTIgnoreOption | encoded: IgnoreFeature |
| `5-2-14-scoring` | 5.2.14 Scoring | encoded: Scoring, ScoringFeature |
| `5-2-15-weights` | 5.2.15 Weights | encoded: DynamicFullTextError, WeightFeature |
| `a-ebnf-for-xquery-3-0-grammar-with-full-text-extensions` | A EBNF for XQuery  3.0  Grammar with Full Text extensions | recorded: The appendix restates the XQuery 3.0 grammar of 08 April 2014, or the XPath 3.0 grammar of that date, with full-text productions. The extractor found no separate production rows. A class per production would restate t... |
| `prod-xquery30-EQName` | A.1 Terminal Symbols | recorded: The appendix restates the XQuery 3.0 grammar of 08 April 2014, or the XPath 3.0 grammar of that date, with full-text productions. The extractor found no separate production rows. A class per production would restate t... |
| `prod-xquery30-CommentContents` | B EBNF for XPath  3.0  Grammar with Full-Text extensions | recorded: The appendix restates the XQuery 3.0 grammar of 08 April 2014, or the XPath 3.0 grammar of that date, with full-text productions. The extractor found no separate production rows. A class per production would restate t... |
| `prod-xpath30-EQName` | B.1 Terminal Symbols | recorded: The appendix restates the XQuery 3.0 grammar of 08 April 2014, or the XPath 3.0 grammar of that date, with full-text productions. The extractor found no separate production rows. A class per production would restate t... |
| `prod-xpath30-CommentContents` | C Static Context Components | encoded: FullTextStaticContext |
| `d-error-conditions` | D Error Conditions | encoded: StaticFullTextError |
| `ERRXQST0079` | E XML Syntax (XQueryX) for XQuery and XPath Full Text 3.0 | encoded: FullTextContainsExpression |
| `e-1-xqueryx-representation-of-xquery-and-xpath-full-text-3-0` | E.1 XQueryX representation of XQuery and XPath Full Text 3.0 | recorded: The section is the XML schema that spells a full-text query. xqft:FullTextContainsExpression aligns with xml1:Element and is not a subclass of it. xml1:Element, skos:definition, is a node delimited by tags and classif... |
| `e-2-xqueryx-stylesheet-for-xquery-and-xpath-full-text-3-0` | E.2 XQueryX stylesheet for XQuery and XPath Full Text 3.0 | recorded: The section is a stylesheet from the XML spelling into the language. The transform is not the language, and this module does not axiomatize an XSLT processor. |
| `e-3-xqueryx-for-xquery-and-xpath-full-text-3-0-example` | E.3 XQueryX for XQuery and XPath Full Text 3.0 example | parent:  |
| `e-3-1-example` | E.3.1 Example | parent:  |
| `e-3-1-1-xquery-solution-in-xquery-and-xpath-full-text-3-0-use-cases` | E.3.1.1 XQuery solution in XQuery and XPath Full Text  3.0  Use Cases: | recorded: The section illustrates a construct already named by a class. An illustrative query is not a second construct. |
| `e-3-1-2-a-solution-in-full-text-xqueryx` | E.3.1.2 A Solution in Full Text XQueryX: | recorded: The section illustrates a construct already named by a class. An illustrative query is not a second construct. |
| `e-3-1-3-transformation-of-full-text-xqueryx-solution-into-xquery-full-text` | E.3.1.3 Transformation of Full Text XQueryX Solution into XQuery Full Text | recorded: The section illustrates a construct already named by a class. An illustrative query is not a second construct. |
| `f-references` | F References | parent:  |
| `f-1-normative-references` | F.1 Normative References | recorded: The section lists bibliographic entries. Those entries are citation records in ontology/references.ttl. A bibliography is a list of publications. The spine does not import the citation vocabulary. |
| `RFC4647` | F.2 Non-normative References | recorded: The section lists bibliographic entries. Those entries are citation records in ontology/references.ttl. A bibliography is a list of publications. The spine does not import the citation vocabulary. |
| `UAX29` | G Acknowledgements (Non-Normative) | recorded: The section names contributors. It states no language construct. |
| `h-glossary-non-normative` | H Glossary (Non-Normative) | encoded: MinimalConformance |
| `GLdt-window-selection` | I Checklist of Implementation-Defined Features (Non-Normative) | recorded: The checklist repeats implementation-defined choices. Tokenization and match options are xqft:Tokenization and xqft:MatchOption. The character-level boundary procedure depends on Unicode Standard Annex #29, revision 1... |
| `j-change-log-non-normative` | J Change Log (Non-Normative) | recorded: The change log records editorial history. It states no construct of the 24 November 2015 language. |

Encoded leaves: 54. Recorded leaves: 47.

