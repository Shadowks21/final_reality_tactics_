package model.units

import util.Json.{*, given}


class Enemies(name: String, hp: Int, defense: Int, var attack: Int, weight: Int)
  extends Units(name, hp, defense, weight) {

  override def id: String = "Enemie"

  override def toJson: JsObj = JsObj(
    "id" -> id,
    "attributes" -> JsArr(
      JsObj("name" -> "name", "value" -> name),
      JsObj("hp" -> "hp", "value" -> hp),
      JsObj("defense" -> "defense", "value" -> defense),
      JsObj("attack" -> "attack", "value" -> attack),
      JsObj("weight" -> "weight", "value" -> weight)
    )
  )
}
