package model.usable

import api.GameObject
import model.units.AbstractCharacter
import util.Json.{*, given}

abstract class AbstractWeapon(name: String, val attack: Int, val weight: Int, val owner: AbstractCharacter)
  extends Usable(name) {
  
}

class Bow(name: String,
          attack: Int,
          weight: Int,
          owner: AbstractCharacter)
  extends AbstractWeapon(name, attack, weight, owner) {

  override def id: String = "Bow"

  override def toJson: JsObj = JsObj(
    "id" -> id,
    "attributes" -> JsArr(
      JsObj("name" -> "name", "value" -> name),
      JsObj("attack" -> "attack", "value" -> attack),
      JsObj("weight" -> "weight", "value" -> weight)
    )
  )



}

class Dagger(name: String,
             attack: Int,
             weight: Int,
             owner: AbstractCharacter)
  extends AbstractWeapon(name, attack, weight, owner) {

  override def id: String = "Dagger"

  override def toJson: JsObj = JsObj(
    "id" -> id,
    "attributes" -> JsArr(
      JsObj("name" -> "name", "value" -> name),
      JsObj("attack" -> "attack", "value" -> attack),
      JsObj("weight" -> "weight", "value" -> weight)
    )
  )
}

class Sword(name: String,
            attack: Int,
            weight: Int,
            owner: AbstractCharacter) extends AbstractWeapon(name, attack, weight, owner) {

  override def id: String = "Sword"

  override def toJson: JsObj = JsObj(
    "id" -> id,
    "attributes" -> JsArr(
      JsObj("name" -> "name", "value" -> name),
      JsObj("attack" -> "attack", "value" -> attack),
      JsObj("weight" -> "weight", "value" -> weight)
    )
  )
}

abstract class MagicWeapon(name: String,
                  attack: Int,
                  weight: Int,
                  owner: AbstractCharacter, var magic_attack: Int)
  extends AbstractWeapon(name, attack, weight, owner) {

}

class Staff(name: String,
            attack: Int,
            weight: Int,
            owner: AbstractCharacter,
            magic_attack: Int)
  extends MagicWeapon(name, attack, weight, owner, magic_attack) {

  override def id: String = "Staff"

  override def toJson: JsObj = JsObj(
    "id" -> id,
    "attributes" -> JsArr(
      JsObj("name" -> "name", "value" -> name),
      JsObj("attack" -> "attack", "value" -> attack),
      JsObj("weight" -> "weight", "value" -> weight)
    )
  )

}

class Wand(name: String,
           attack: Int,
           weight: Int,
           owner: AbstractCharacter,
           magic_attack: Int)
  extends MagicWeapon(name, attack, weight, owner, magic_attack) {

  override def id: String = "Wand"

  override def toJson: JsObj = JsObj(
    "id" -> id,
    "attributes" -> JsArr(
      JsObj("name" -> "name", "value" -> name),
      JsObj("attack" -> "attack", "value" -> attack),
      JsObj("weight" -> "weight", "value" -> weight)
    )
  )
}
