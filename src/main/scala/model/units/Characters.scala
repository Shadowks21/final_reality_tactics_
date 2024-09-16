package model.units

import api.GameObject
import model.usable.{AbstractWeapon, Usable}
import util.Json.{*, given}

import scala.collection.mutable.ArrayBuffer

/**
 * Abstract Class for Characters of the game
 * @param name Name of de Character
 * @param hp Health points of the Character
 * @param defense Defense of the Character
 * @param weight Weight of the Character
 */
abstract class AbstractCharacter(name: String, hp: Int, defense: Int,
                                 weight: Int) extends Units(name, hp, defense, weight) with GameObject {

  var weapon: AbstractWeapon
  var inventory: ArrayBuffer[Usable]

  def setWeapon(weapon: AbstractWeapon): Unit
}

/**
 * Knight Class
 * @param name Name of the Knight
 * @param hp Health points of the Knight
 * @param defense Defense of the Knight
 * @param weight Weight of the Knight
 */
class Knight(name: String, hp: Int, defense: Int, weight: Int)
  extends AbstractCharacter(name, hp, defense, weight) with GameObject{

  override def id: String = "Knight"

  override def toJson: JsObj = {
    JsObj(
      "id" -> id,
      "attributes" -> JsArr(
        JsObj("name" -> name, "value" -> name),
        JsObj("hp" -> "hp", "value" -> hp),
        JsObj("defense" -> "defense", "value" -> defense),
        JsObj("weigth" -> "weight", "value" -> weight))
    )
  }
  var weapon: AbstractWeapon = _
  var inventory: ArrayBuffer[Usable] = ArrayBuffer.empty

  override def setWeapon(util: AbstractWeapon): Unit = weapon = util

  override def equals(obj: Any): Boolean = {
    obj match
      case m: Knight => name == m.name && hp == m.hp && defense == m.defense && weight == m.weight
      case _ => false
  }
}

/**
 * Thief Class
 * @param name    Name of the Thief
 * @param hp      Health points of the Thief
 * @param defense Defense of the Thief
 * @param weight  Weight of the Thief
 */
class Thief(name: String, hp: Int, defense: Int, weight: Int) extends AbstractCharacter(name, hp, defense, weight) with GameObject {
  override def id: String = "Thief"

  override def toJson: JsObj = {
    JsObj(
      "id" -> id,
      "attributes" -> JsArr(
        JsObj("name" -> name, "value" -> name),
        JsObj("hp" -> "hp", "value" -> hp),
        JsObj("defense" -> "defense", "value" -> defense),
        JsObj("weigth" -> "weight", "value" -> weight))
    )
  }

  var weapon: AbstractWeapon = _
  var inventory: ArrayBuffer[Usable] = ArrayBuffer.empty

  override def setWeapon(util: AbstractWeapon): Unit = weapon = util

  override def equals(obj: Any): Boolean = {
    obj match
      case m: Thief => name == m.name && hp == m.hp && defense == m.defense && weight == m.weight
      case _ => false
  }

}

/**
 * Archer Class
 * @param name    Name of the Archer
 * @param hp      Health points of the Archer
 * @param defense Defense of the Archer
 * @param weight  Weight of the Archer
 */
class Archer(name: String, hp: Int, defense: Int, weight: Int)
  extends AbstractCharacter(name, hp, defense, weight) with GameObject {

  override def id: String = "Archer"

  override def toJson: JsObj = {
    JsObj(
      "id" -> id,
      "attributes" -> JsArr(
        JsObj("name" -> name, "value" -> name),
        JsObj("hp" -> "hp", "value" -> hp),
        JsObj("defense" -> "defense", "value" -> defense),
        JsObj("weigth" -> "weight", "value" -> weight))
    )
  }

  var weapon: AbstractWeapon = _
  var inventory: ArrayBuffer[Usable] = ArrayBuffer.empty

  override def setWeapon(util: AbstractWeapon): Unit = weapon = util

  override def equals(obj: Any): Boolean = {
    obj match
      case m: Archer => name == m.name && hp == m.hp && defense == m.defense && weight == m.weight
      case _ => false
  }

}


abstract class MagicCharacter(name: String, hp: Int, defense: Int, weight: Int, var mana: Int)
  extends AbstractCharacter(name, hp, defense, weight) {

}

class WhiteWizard(name: String, hp: Int, defense: Int, weight: Int, mana: Int)
  extends MagicCharacter(name, hp, defense, weight, mana) with GameObject {

  override def id: String = "White Wizard"

  override def toJson: JsObj = {
    JsObj(
      "id" -> id,
      "attributes" -> JsArr(
        JsObj("name" -> name, "value" -> name),
        JsObj("hp" -> "hp", "value" -> hp),
        JsObj("defense" -> "defense", "value" -> defense),
        JsObj("weigth" -> "weight", "value" -> weight))
    )
  }

  var weapon: AbstractWeapon = _
  var inventory: ArrayBuffer[Usable] = ArrayBuffer.empty

  override def setWeapon(util: AbstractWeapon): Unit = weapon = util

  override def equals(obj: Any): Boolean = {
    obj match
      case m: WhiteWizard => name == m.name && hp == m.hp && defense == m.defense && weight == m.weight
      case _ => false
  }
}

class BlackMagician (name: String, hp: Int, defense: Int, weight: Int, mana: Int)
  extends MagicCharacter(name, hp, defense, weight, mana) with GameObject {

  override def id: String = "Black Magician"

  override def toJson: JsObj = {
    JsObj(
      "id" -> id,
      "attributes" -> JsArr(
        JsObj("name" -> name, "value" -> name),
        JsObj("hp" -> "hp", "value" -> hp),
        JsObj("defense" -> "defense", "value" -> defense),
        JsObj("weight" -> "weight", "value" -> weight))
    )
  }

  var weapon: AbstractWeapon = _
  var inventory: ArrayBuffer[Usable] = ArrayBuffer.empty

  override def setWeapon(util: AbstractWeapon): Unit = weapon = util

  override def equals(obj: Any): Boolean = {
    obj match
      case m: BlackMagician => name == m.name && hp == m.hp && defense == m.defense && weight == m.weight
      case _ => false
  }

}

