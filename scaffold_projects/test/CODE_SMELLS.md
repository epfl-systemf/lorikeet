# Find-specific code smells

## Nested side-effecting `if`

**Description:** Two nested guards protect the same side effect. Combining the guards makes the condition and traversal step visible together.

**Pattern:**

```scala
if `?outer` then
  if `?inner` then
    `?body`
```

**Example:**

```scala
if entry.isDirectory() then
  if entry.hasChildren() then
    findAllAndPrint(entry.firstChild())
```

**Rewrite:**

```scala
if entry.isDirectory() && entry.hasChildren() then
  findAllAndPrint(entry.firstChild())
```

## Discarded Boolean result

**Description:** When a non-final `if` is used only for its side effect, its result is discarded. Literal `true` and `false` results contribute no side effect and can be removed while retaining the effectful statement.

**Pattern:**

```scala
{
  `?before`: @mult
  if `?condition` then
    `?firstEffect`
    `?moreEffects`: @mult
    true
  else false
  `?next`
  `?after`: @mult
}
```

**Example:**

```scala
if !entry.isDirectory() && entry.size() >= minSize then
  println(entry.path())
  true
else
  false

checkSibling()
```

**Rewrite:**

```scala
if !entry.isDirectory() && entry.size() >= minSize then
  println(entry.path())

checkSibling()
```

## Discarded `false` else branch

**Description:** When a non-final `if` is used only for its side effect, its result is discarded. A literal `false` branch contributes no side effect and can be removed. The following expression in the pattern is what proves the `if` is non-final.

**Pattern:**

```scala
{
  `?before`: @mult
  if `?condition` then `?body` else false
  `?next`
  `?after`: @mult
}
```

**Example:**

```scala
if entry.isDirectory() && entry.hasChildren() then
  findAllAndPrint(entry.firstChild())
else
  false

checkChildren()
```

**Rewrite:**

```scala
if entry.isDirectory() && entry.hasChildren() then
  findAllAndPrint(entry.firstChild())

checkChildren()
```

## Single-use recursive helper

**Description:** A local recursive helper with the same signature as its outer function is immediately called once. The outer function can perform the recursion itself.

**Pattern:**

```scala
def `?outer`(`?outerArg`: `?argType`): `?resultType` =
  def `?helper`(`?helperArg`: `?argType`): `?resultType` =
    `?body`
  `?helper`(`?outerArg`)
```

**Example:**

```scala
def findEmptyAndPrint(entry: cs214.Entry): Boolean =
  def iter(entry: cs214.Entry): Boolean =
    val here = !entry.isDirectory() && entry.size() == 0
    here || (entry.hasNextSibling() && iter(entry.nextSibling()))

  iter(entry)
```

**Rewrite:**

```scala
def findEmptyAndPrint(entry: cs214.Entry): Boolean =
  val here = !entry.isDirectory() && entry.size() == 0
  here ||
    (entry.hasNextSibling() && findEmptyAndPrint(entry.nextSibling()))
```

## Mutable search state

**Description:** A mutable `var` accumulates whether traversal found a result. Separate immutable Boolean results for the current entry, children, and siblings express the recursive structure directly.

**Patterns:**

```scala
var `?name`: `?` = `?initial`
var `?name` = `?initial`
var `?name`: `?`
```

**Example:**

```scala
var found = false
if entry.name() == name then
  found = true
if entry.hasNextSibling() then
  found = findByNameAndPrint(entry.nextSibling(), name) || found
found
```

**Rewrite:**

```scala
val here = entry.name() == name
val inSiblings =
  entry.hasNextSibling() && findByNameAndPrint(entry.nextSibling(), name)
here || inSiblings
```

## Explicit `return` in return position

**Description:** Scala returns a function's final expression automatically. An explicit `return` on the last line adds noise without changing control flow.

**Pattern:**

```scala
return `?value`
```

**Example:**

```scala
return found
```

**Rewrite:**

```scala
found
```

## Uppercase parameter names

**Description:** Term parameters use lower camel case in Scala. Uppercase names also resemble types or singleton objects and make the helper harder to read.

**Pattern:**

```scala
def helperParcours(
  `?F`: cs214.Entry => Boolean,
  `?E`: cs214.Entry
): Boolean = `?body`
```

**Example:**

```scala
def helperParcours(
  F: cs214.Entry => Boolean,
  E: cs214.Entry
): Boolean =
  F(E)
```

**Rewrite:**

```scala
def helperParcours(
  predicate: cs214.Entry => Boolean,
  entry: cs214.Entry
): Boolean =
  predicate(entry)
```

## Higher-order abstraction before the refactoring lesson

**Description:** The mandatory Find lab asks students to practice direct structural recursion. A generic predicate helper anticipates a later refactoring exercise and hides the traversal that this submission should demonstrate.

**Pattern:**

```scala
def `?function`(
  `?predicate`: cs214.Entry => Boolean,
  `?entry`: cs214.Entry
): Boolean = `?body`
```

The reversed parameter order and an imported `Entry` name are matched as well.

**Example:**

```scala
def applyPredicate(
  predicate: cs214.Entry => Boolean,
  entry: cs214.Entry
): Boolean =
  predicate(entry)
```

**Rewrite:**

```scala
def findByNameAndPrint(entry: cs214.Entry, name: String): Boolean =
  val here = entry.name() == name
  val inChildren =
    entry.isDirectory() && entry.hasChildren() &&
      findByNameAndPrint(entry.firstChild(), name)
  val inSiblings =
    entry.hasNextSibling() &&
      findByNameAndPrint(entry.nextSibling(), name)
  here || inChildren || inSiblings
```

## Trailing semicolon

**Description:** Scala 3 does not require a semicolon at the end of most lines. Remove it only when the following line cannot be parsed as a continuation of the current expression.

**Pattern:**

```regex
;(?=[ \t]*(?://[^\r\n]*)?(?:\r?\n|$))
```

**Example:**

```scala
println(entry.path());
```

**Rewrite:**

```scala
println(entry.path())
```
