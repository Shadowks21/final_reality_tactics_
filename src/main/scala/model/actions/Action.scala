package model.actions

import api.GameObject
import model.usable.{AbstractPotion, AbstractWeapon, Usable}
import util.Json.{*, given}

import scala.collection.mutable.ArrayBuffer

abstract class ActionWithUsable(name: String) extends IAction(name) {
  var targets: ArrayBuffer[Usable]
}

class Attack(name: String) extends ActionWithUsable(name) with  GameObject{
  var targets: ArrayBuffer[Usable] = ArrayBuffer.empty

  override def id: String = "Attack"

  override def toJson: JsObj = JsObj(
    "id" -> id,
    "action" -> s"Attack→${name}",
    "targets" -> JsArr(targets.map(_.toJson))
  )
}

class SetWeapon(name: String) extends ActionWithUsable(name) with GameObject {
  var targets: ArrayBuffer[Usable] = ArrayBuffer.empty

  override def id: String = "Set Weapon"

  override def toJson: JsObj = JsObj(
    "id" -> id,
    "action" -> s"Attack→${name}",
    "targets" -> JsArr(targets.map(_.toJson))
  )

}

class ConsumePotion(name: String) extends ActionWithUsable(name) with GameObject {
  var targets: ArrayBuffer[Usable] = ArrayBuffer.empty

  override def id: String = "Consume Potion"

  override def toJson: JsObj = JsObj(
    "id" -> id,
    "action" -> s"Attack→${name}",
    "targets" -> JsArr(targets.map(_.toJson))
  )
}

abstract class NoUsableAction(name: String) extends IAction(name)

class Move(name: String) extends NoUsableAction(name) with GameObject {

  override def id: String = "Move"

  override def toJson: JsObj = JsObj(
    "id" -> id,
    "action" -> s"Attack→${name}"
  )
}

class Thunder(name: String) extends NoUsableAction(name) with GameObject {

  override def id: String = "Attack"

  override def toJson: JsObj = JsObj(
    "id" -> id,
    "action" -> s"Attack→${name}"
  )
}

class Meteorite(name : String) extends NoUsableAction(name) with GameObject {

  override def id: String = "Meteorite"

  override def toJson: JsObj = JsObj(
    "id" -> id,
    "action" -> s"Attack→${name}"
  )

}

class Recovery(name: String) extends NoUsableAction(name) with GameObject {

  override def id: String = "Recovery"

  override def toJson: JsObj = JsObj(
    "id" -> id,
    "action" -> s"Attack→${name}"
  )
}

