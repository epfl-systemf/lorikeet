package anagrams

import cs214.*
import java.text.Normalizer
import java.util.Locale

type Word = String
type Sentence = List[Word]

/** A set of words that are all anagrams of each other
  *
  * For example `{eat, tea, ate}` are all in the same equivalence class
  */
type EquivalenceClass = Set[Word]

/** A `LetterBag` is a multiset of lowercase letters. */
type LetterBag = MultiSet[Char]

/** A `Dictionary` is a mapping from letter bags to corresponding words.
  *
  * For example, if the original word list contains the entries `ate`, `eat`,
  * `tea`, `ball`, then the resulting `Dictionary` will contain two entries:
  * {{{
  * {a, e, t} -> Set("ate", "eat", "tea")
  * {a, b, l, l} -> Set("ball")
  * }}}
  */
type Dictionary = Map[LetterBag, EquivalenceClass]

/** Removes diacritics and all non-alphabetic characters from `s`. */
def normalizeString(str: String): String =
  Normalizer
    .normalize(str, Normalizer.Form.NFD)
    .replaceAll("\\p{InCombiningDiacriticalMarks}+", "")
    .replaceAll("[^a-zA-Z]+", "")
    .toLowerCase(Locale.ROOT)
    .ensuring(_.forall(c => 'a' <= c && c <= 'z'))

/** Normalizes a string `str` and converts it into a LetterBag. */
def computeLetterBag(str: String): LetterBag =
  MultiSet.from(normalizeString(str))(_ < _)

/** Converts a sentence `s` into the corresponding letter bag. */
def sentenceLetters(s: Sentence): LetterBag =
  computeLetterBag(s.mkString)

/** Constructs a dictionary from a word list. The keys of the resulting map are
  * letter bags. The values are sets of words that share the same letters. This
  * map makes it easy to obtain all the anagrams of a word given its letters.
  */
def createDictionary(wordlist: Set[String]): Dictionary =
  ???

/** Returns a tree of all complete anagram sentences of the given letters using
  * words from the given dictionary.
  *
  * @param dict
  *   A dictionary of known words, grouped into equivalence classes.
  * @param letters
  *   The letters to create an anagram from.
  *
  * For example, when given {a, a, a, b, n, n} (the letters in “banana”) anagram
  * could produce the following tree:
  * {{{
  * .
  * ├── a
  * │   ├── an
  * │   │   └── ban
  * │   └── ban
  * │       └── an
  * ├── an
  * │   ├── a
  * │   │   └── ban
  * │   └── ban
  * │       └── a
  * ├── ban
  * │   ├── a
  * │   │   └── an
  * │   └── an
  * │       └── a
  * └── banana
  * }}}
  * Which corresponds to this Scala entity:
  * {{{
  * List(
  *   Branch(Set("a"),List(
  *     Branch(Set("an"),List(
  *       Branch(Set("ban"),Nil))),
  *     Branch(Set("ban"),List(
  *       Branch(Set("an"),Nil))))),
  *
  *   Branch(Set("an"),List(
  *     Branch(Set("a"),List(
  *       Branch(Set("ban"),Nil))),
  *     Branch(Set("ban"),List(
  *       Branch(Set("a"),Nil))))),
  *
  *   Branch(Set("ban"),List(
  *     Branch(Set("a"),List(
  *       Branch(Set("an"),Nil))),
  *     Branch(Set("an"),List(
  *       Branch(Set("a"),Nil))))),
  *
  *   Branch(Set("banana"), Nil),
  * )
  * }}}
  *
  * The different sentences do not have to be output in the order shown above:
  * any order is fine as long as all the anagrams are there. Every word returned
  * has to exist in the dictionary.
  *
  * Note: If the words of the sentence are in the dictionary, then the sentence
  * is an anagram of itself, and it must appear in the result.
  */
def anagrams(dict: Dictionary, letters: LetterBag): AnagramsTree =
  ???
