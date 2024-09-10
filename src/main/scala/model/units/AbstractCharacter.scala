package model.units

import model.usable.AbstractUsable
import model.usable.weapon.AbstractWeapon

import scala.collection.mutable.ArrayBuffer

abstract class AbstractCharacter(override val name: String,
                                 override val hp: Int,
                                 override val defense: Int,
                                 override val weight: Int)
  extends AbstractUnit(name, hp, defense, weight) {

  var weapon: ArrayBuffer[AbstractWeapon]
  var inventory: ArrayBuffer[AbstractUsable]
}
