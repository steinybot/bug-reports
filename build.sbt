import _root_.io.circe.syntax._

lazy val foo = taskKey[String]("Fooness")

foo := {
  val values = List(1, 2, 3)
  val json = values.asJson
  json.toString
}