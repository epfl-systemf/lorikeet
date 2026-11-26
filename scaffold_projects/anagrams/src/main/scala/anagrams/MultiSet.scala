package anagrams

/** A multiset (also known as a bag) is a generalization of a set that allows
  * for multiple occurrences of the same element. Elements of the set should be
  * represented using a unique _canonical_ representation.
  *
  * Two multisets containing the same occurrences of the same elements should be
  * equal using default scala equality:
  * {{{
  * // Given that both m1 and m2 contain elements {a, a, b, b, b}
  * m1 == m2 // true
  * }}}
  */
type MultiSet[+A] =
  Any // TODO: modify this

extension [A](set: MultiSet[A])
  /** Returns the list of all subsets of a given MultiSet
    *
    * This always includes the original multiset itself and the empty multiset.
    *
    * For example, the subsets of `{a, a, b}` are `{}, {a}, {a, a}, {b}, {a, b},
    * {a, a, b}`
    *
    * Note that the order in which subsets are returned does not matter.
    * However, individual subsets must remain canonical.
    */
  def subsets: List[MultiSet[A]] =
    ???

  /** Subtracts multiset `other` from this multiset
    *
    * For example, `{1,2,2,2,3,4,4} - {1,1,2}` is `{2,2,3,4,4}`.
    *
    * Note: the resulting set must be a valid multiset: it must be canonical and
    * have no zero entries.
    */
  def subtract(other: MultiSet[A]): MultiSet[A] =
    ???

object MultiSet:
  /** Creates a MultiSet from a given sequence, using the given comparison
    * function.
    *
    * @param lt
    *   the comparison function which tests whether its first argument precedes
    *   its second argument in the desired ordering.
    * @see
    *   https://dotty.epfl.ch/api/scala/collection/SeqOps.html#sortWith
    */
  def from[A](seq: Seq[A])(lt: (A, A) => Boolean): MultiSet[A] =
    ???
