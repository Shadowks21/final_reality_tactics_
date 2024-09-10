package model.units.enemies

import model.units.AbstractUnit
class Enemies(override val name: String, override val hp: Int, override val defense: Int, override val weight: Int)
  extends AbstractUnit(name, hp, defense, weight) {

}
