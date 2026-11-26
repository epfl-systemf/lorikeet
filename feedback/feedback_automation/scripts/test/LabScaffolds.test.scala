//> using file ../Check.scala
//> using test.dep org.scalameta::munit:1.3.6

import java.nio.charset.StandardCharsets.UTF_8
import java.nio.file.{Files, Path, Paths}
import scala.jdk.CollectionConverters.*

/** Checks that minimal lab scaffolds can analyze synthetic student submissions. */
class LabScaffoldsTest extends munit.FunSuite:
  override def munitTimeout: scala.concurrent.duration.Duration =
    scala.concurrent.duration.Duration(900, "seconds")

  private def copyScaffold(from: Path, to: Path): Unit =
    val paths = Files.walk(from)
    try paths.iterator().asScala.foreach { source =>
      val relative = from.relativize(source)
      val excluded = relative.iterator().asScala.exists { part =>
        Set("target", ".bsp", ".git.local.backup", ".scala-build").contains(part.toString)
      }
      if !excluded then
        val dest = to.resolve(relative)
        if Files.isDirectory(source) then Files.createDirectories(dest)
        else if Files.isRegularFile(source) then Files.copy(source, dest)
    }
    finally paths.close()

  for (labName, target, source) <- Seq(
      ("find", "src/main/scala/find/find.scala",
        "package find\nimport find.cs214.Entry\nobject Submission:\n  def check(entry: Entry, b: Boolean): Boolean = if b then true else false\n"),
      ("boids", "src/main/scala/boids/BoidLogic.scala",
        "package boids\nimport cs214.BoidSequence\ndef tickWorld(boids: BoidSequence, physics: Physics): BoidSequence = boids\ndef check(b: Boolean): Boolean = if b then true else false\n"),
      ("calculator", "src/main/scala/calculator/tiny/TinyEvaluator.scala",
        "package calculator.tiny\nimport calculator.Evaluator\nclass TinyEvaluator extends Evaluator[TinyExpr, Double]:\n  def evaluate(e: TinyExpr): Double = 1.0\n  def check(b: Boolean): Boolean = if b then true else false\n"),
      ("huffman-coding", "src/main/scala/huffman/HuffmanImpl.scala",
        "package huffman\ntrait HuffmanImpl[T] extends HuffmanBase[T]:\n  def check(b: Boolean): Boolean = if b then true else false\n"),
      ("anagrams", "src/main/scala/anagrams/Anagrams.scala", "")
  ) do
    test(s"$labName analyzes a synthetic submission using shared rules") {
      val root = Files.createTempDirectory("lorikeet-scaffold-")
      val original = Paths.get("scaffold_projects").toAbsolutePath.normalize()
      val lab = root.resolve(labName)
      copyScaffold(original.resolve(labName), lab)
      Files.copy(original.resolve("common.lorikeet.conf"), root.resolve("common.lorikeet.conf"))
      val student = root.resolve("students/student")
      Files.createDirectories(student)
      val content = if labName == "anagrams" then
        Files.readString(original.resolve(labName).resolve(target), UTF_8) +
          "\ndef scaffoldCheck(b: Boolean): Boolean = if b then true else false\n"
      else source
      Files.writeString(student.resolve(Paths.get(target).getFileName), content, UTF_8)
      val output = root.resolve("output")
      val cfg = CheckTool.Config(lab, student.getParent,
        output.resolve("diffs"), output.resolve("histories"),
        output.resolve("originals"), output.resolve("lints"),
        output.resolve("results.json"), output.resolve("tmp"), Seq(lab.resolve(target)))
      Seq(cfg.diffDir, cfg.historyDir, cfg.originalDir, cfg.lintDir, cfg.tmpDir)
        .foreach(Files.createDirectories(_))
      val originalTarget = if Files.isRegularFile(lab.resolve(target)) then Some(Files.readAllBytes(lab.resolve(target)).toSeq) else None
      val result = CheckTool.checkStudent(student, cfg)
      assert(result.isInstanceOf[CheckTool.IssuesFound], s"$labName: $result in $root")
      val history = ujson.read(Files.readString(cfg.historyDir.resolve("student.history.json"), UTF_8))
      val steps = history("files")(0)("steps").arr
      assert(steps.exists(_("rule").str == "if c then true else false"), s"$labName: $steps")
      val restored = if Files.isRegularFile(lab.resolve(target)) then Some(Files.readAllBytes(lab.resolve(target)).toSeq) else None
      assertEquals(restored, originalTarget, "the scaffold target should be restored")
    }
