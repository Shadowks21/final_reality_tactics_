package model.units.characters

import model.units.AbstractUnit
import model.usable.AbstractUsable
import model.usable.weapon.AbstractWeapon

import scala.collection.mutable.ArrayBuffer

class Knight(override val name: String,
             override val hp: Int,
             override val defense: Int,
             override val weight: Int)
  extends AbstractUnit(name, hp, defense, weight) {
  var weapon: ArrayBuffer[AbstractWeapon] = ArrayBuffer.empty(1)
  var inventory: ArrayBuffer[AbstractUsable] = ArrayBuffer.empty
}
