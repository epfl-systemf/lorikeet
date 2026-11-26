# Lab rule sets

Each lab's `.lorikeet.conf` is its authoritative configuration. It includes
`../common.lorikeet.conf` for Boolean rewrites that do not depend on teaching
policy. Find inserts the shared rules after its contextual rules, so its more
specific transformations take precedence; other labs place their own rules
before or after the shared rules as their configuration states. Rule order is
significant: the first applicable rewrite runs first.

## Including shared rules

Lorikeet loads HOCON from `.lorikeet.conf` (or the `RULES_CONF` environment
variable). A lab can include a file relative to its configuration file:

```hocon
include file("../common.lorikeet.conf")

rules = ${rules} [
  # Lab-specific rules go here.
]
```

`common.lorikeet.conf` uses `rules = ${?rules} [...]`, which appends its
rules to any earlier rules. The lab example above then appends its rules to
the shared rules. Place the include after an existing rules list to run that
list first, or between lists as in Find. Use the same append pattern for
`token-rules` when composing token rules. An ordinary `rules = [...]`
assignment replaces the earlier list. Included files must be present beside
the scaffold, including when copying it elsewhere.

## Running against submissions

The three minimal Calculator, Huffman and Anagrams scaffolds include the
compiler definitions needed by submitted code and the Scalafix/Scalafmt setup
used by `Check.scala`. Publish `0.1.0-local` as shown in the root README.
Configure target files in `Check.scala` to match the submission: for example,
`calculator/tiny/TinyEvaluator.scala`, `huffman/HuffmanImpl.scala`, or
`anagrams/Anagrams.scala` under `src/main/scala`. Anagrams submissions can
also include `anagrams/MultiSet.scala` as a second target. The batch runner restores any pre-existing target file after each submission,
and removes targets that did not exist before the run.

The remaining rules are lab-specific: a style recommendation, permitted API,
or available higher-order function can depend on the lab and course stage.
There is no assumed course ordering encoded by `upto` or `from` files; introduce
one only after the lab sequence and policies are established.

The old common set is preserved in `boids/legacy-common.lorikeet.conf` for
review, but is not loaded: it mixes general patterns with Find-specific advice
and overlaps with lab rules. Boids therefore receives fewer shared rules until
that review is complete.

## Remaining note-based work

- Find: audit the existing control-flow and recursion rules against the local
  Find notes, including equality and early-return suggestions. The demonstration
  test expects an `Entry.size()` comparison rewrite that is not implemented.
- Boids: assess normalization, norm, fold-to-map/sum and Boid equality examples;
  validate floating-point special values and side effects before rewriting.
- Calculator: cover interpolation, single-use helpers and error-result matching;
  verify evaluation order and signed-zero behavior.
- Huffman: cover list construction, map/find/flatMap, stored tree fields and
  sorting restrictions; determine which suggestions are course-stage dependent.
- Anagrams: gather examples and course policy before adding further rules.

The local `*_notes.local.md` files contain ideas and open questions, not an
exhaustive set of approved semantics. Lint-only observations should be reviewed
on representative submissions before being used for feedback.
