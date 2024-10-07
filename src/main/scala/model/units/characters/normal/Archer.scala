package model.units.characters.normal

import model.units.characters.AbstractCharacter

/**
 * Archer Class, extends from the AbstractCharacter abstract class.
 *
 * @param name    Name of the Archer
 * @param hp      Health points of the Archer
 * @param defense Defense of the Archer
 * @param weight  Weight of the Archer
 */
class Archer(name: String, hp: Int, defense: Int, weight: Int, unit_id: Int)
  extends AbstractCharacter(name, hp, defense, weight, unit_id) {
  
}
