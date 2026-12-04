def weight(tree: CodeTree[T]): Int =
    tree match
      case Leaf(_, w) => w
      case Fork(left, right, _, w) => weight(left) + weight(right)
// not a style issue, but for Fork, they can just return w

  def symbols(tree: CodeTree[T]): List[T] =
    tree match
      case Leaf(symbol, _) => List(symbol)
      case Fork(left, right, symbol, _) => symbols(left) ++ symbols(right)
// same as the previous one -> just return symbol in Fork branch

symbols(l).union(symbols(r))
// use ++ instead?

symbols(l) ::: symbols(r)
// double check this?

.:::
// use ` ::: `

for ... yield ...
// don't use fors -> too soon (maybe we can rewrite simple ones to map?)

List[(T, Int)]()
// use List.empty[(T, Int)] (make sure to also rewrite the type parameters here)

List()
// -> List.empty

symbols match
  case Nil => Nil
  case _ => symbols.groupBy(identity).map((sym, list) => (sym, list.size)).toList.sortBy( (_, count) => count )
// useless match?

symbols.groupBy(identity).map((value, list) => (value, list.size)).toList
// symbols.groupBy(identity).mapValues(_.size).toList

symbols.groupBy(identity).map { case (sym, list) => (sym, list.size) }.toList
// no need for case with tuples

def rattata...
// do not call your functions rattata :eyes:

.filter(p).length
// -> .count(p)

sth == _
// yoda condition

x => sth == x
// yoda condition

.sortBy(p)
// too soon

.sortWith(p)
// too soon

.sorted
// too soon

case Tuple2(...)
// just case (...)

def makeOrderedLeafListIter(f: List[(T, Int)]): List[Leaf[T]] =
  f match
    case head :: next => Leaf(head._1,head._2)::makeOrderedLeafListIter(next)
    case Nil => Nil
// this is just specialized map

  def makeOrderedLeafList(freqs: List[(T, Int)]): List[Leaf[T]] =
    def loop(freqs: List[(T, Int)], leaves: List[Leaf[T]]): List[Leaf[T]] = freqs.match
      case head :: next =>
        loop(next, leaves.appended(Leaf(head._1, head._2)))
      case Nil => leaves
    loop(freqs, Nil).sortBy(l => l.weight)
// map again

    trees match
      case x :: Nil => true
      case _ => false
// trees.length == 1

 trees match
      case Nil => false
      case _ :: Nil => true
      case _ => false
// same as above

    trees match
      case x:: xs => if xs == Nil then true else false
      case _ => false
// same (and a few other alternatives e.g. with guards)

.::
// -> use ` :: `


  trees match
      case Nil => Nil
      case single :: Nil => trees
      case first :: second :: tail =>
        val merged = makeCodeTree(first, second)
        (merged :: tail).sortBy(weight)
// this is the same match ordering issue as in calculator


Fork(hd1, hd2, symbols(hd1) ++ symbols(hd2), weight(hd1) + weight(hd2))
// use the library function makeCodeTree

List(a, b).flatten
// -> a ++ b

.map(x => f(x))
// -> .map(f) (note on currying)

if c then pure_expr (in stmt position)
// dead code

   if isSingleton(trees) then trees
    else
      trees match
        case left :: right :: rest =>{
          val new_tree = makeCodeTree(left, right)
          (new_tree :: rest).sortBy(weight)
        }
        case _ => trees //singleton case
// 2 singleton cases, just remove the if


  isDone(trees) match
      case true => trees
      case false => until(isDone, merge)(merge(trees))
// this is an if

while c do ...
// don't use while (should be part of find already)

if !isDone(trees) then ... else ...
// why the negativity?

if (bits.isEmpty) Some((symbol, Nil))
else Some((symbol, bits))
// why the if?

inner help that could've been the main function (debrief?)

letting the recursive function handle the edge-case (debrief?)

  def codeBits(table: CodeTable)(symbol: T): List[Bit] =
    table match
      case List() => List()
      case (s, _)::xs if s != symbol => codeBits(xs)(symbol)
      case (s, bits)::_ if s == symbol => bits
      case _=> List()
// use .find

  def codeBits(table: CodeTable)(symbol: T): List[Bit] =
    table match
      case Nil => Nil
      case (x,xs) :: next => if x == symbol then xs
        else codeBits(next)(symbol)
// use .find

table.filter(x => x._1 == symbol).head._2
// use .find

.flatMap(x => f(a)(x))
.flatMap(f(a)(_))
// -> .flatMap(f(a)) currying (debrief?)

text.foldRight(List.empty[Bit])((char, acc) => codeBits(codeTable)(char) ::: acc)
// -> flatMap

 @annotation.tailrec
    def loop(remaining: List[T], acc: List[Bit]): List[Bit] = remaining match
     case Nil => acc.reverse                               // reverse once at end
     case x :: xs =>
       val bits = codeBits(table)(x)
       loop(xs, bits.reverse ::: acc)                      // prepend reversed bits

    loop(text, Nil)
// this is flatMap with some reverse + order change

people don't use `mergeCodeTables` in `def convert` -> check occurances?

