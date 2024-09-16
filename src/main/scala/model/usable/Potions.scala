package model.usable

import api.GameObject
import spray.json.JsObject
import util.Json.{*, given}

/**
 * Abstract class of every potion in the game
 *
 * @param name The name of the potion
 */
abstract class AbstractPotion(name: String) extends Usable(name) {
  
}
// Types of potion -----------------------------------------------------------------

class Healing(name: String) extends AbstractPotion(name) with GameObject{
  override def id: String = "Healing"

  override def toJson: JsObj = JsObj("id" -> id, "name" -> name)

}

class MagicForce(name: String) extends AbstractPotion(name) with GameObject {
  override def id: String = "Magic Force"

  override def toJson: JsObject = JsObj("id" -> id, "name" -> name)

}

class Mana(name: String) extends AbstractPotion(name) with GameObject {
  override def id: String = "Mana"

  override def toJson: JsObject = JsObj("id" -> id, "name" -> name)

}

class Strength(name: String) extends AbstractPotion(name) with GameObject {
  override def id: String = "Strength"

  override def toJson: JsObject = JsObj("id" -> id, "name" -> name)

}


