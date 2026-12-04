  if entry.isDirectory() && entry.hasChildren() then
    findAllAndPrint(entry.firstChild())
  else
    false
  ...
// if with an unused else branch

if !entry.isDirectory() && entry.size() >= minSize then
    println(entry.path())
    true
  else
    ...
  ...
// unused literal at the end of the block

  val inChildren =
    if entry.isDirectory() && entry.hasChildren() then
      findBySizeEqAndPrint(entry.firstChild(), size)
    else
      false
// bool literal branch

    val inChildren =
      if entry.isDirectory() then
        if entry.hasChildren() then
          findFirstByNameAndPrint(entry.firstChild(), name)
        else
          false
      else
        false
// unnecessarily nested if

  var matching = false
// var usage

    return true
// early return (double check)

def Iter(entry: cs214.Entry): Boolean =
    var found = false

    if !entry.isDirectory() && entry.size() == size then
      println(entry.path())
      found = true

    if entry.isDirectory() && entry.hasChildren() then
      found = Iter(entry.firstChild()) || found

    if entry.hasNextSibling() then
      found = Iter(entry.nextSibling()) || found

    return found
// return in a return position

  found | foundInChildren
// use || instead? (double check)

name.equals(entry.name())
// use ==

  if entry.isDirectory() then
    if entry.hasChildren() then
      findAllAndPrint(entry.firstChild())
// unnecessarily nested side-effecting if

...;
// using semicolons

if entry.hasChildren() then false else true
// just use negation

while(p.hasNextSibling()) {
      p = p.nextSibling()
      if (p.name() == name && !p.isDirectory()) {
        println(p.path())
        b = true
    }
}
// no whiles -> use recursion

def helperParcours(F: cs214.Entry => Boolean, E: cs214.Entry): Boolean =
// name variables with lowerCase (double check)

HOFs
// too early

a == true
a == false
// a or !a






def findEmptyAndPrint(entry: cs214.Entry): Boolean =

  def Iter(entry: cs214.Entry): Boolean =
    var found = false

    if ( entry.isDirectory() && !entry.hasChildren() ) || ( !entry.isDirectory() && entry.size() == 0 ) then
      println(entry.path())
      found = true

    if entry.isDirectory() && entry.hasChildren() then
      found = Iter(entry.firstChild()) || found

    if entry.hasNextSibling() then
      found = Iter(entry.nextSibling()) || found

    return found

  Iter(entry)
// Helper function that is used only once and immediately called (with the same signature as the outer function)



