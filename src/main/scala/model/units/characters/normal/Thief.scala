package model.units.characters.normal

import model.units.characters.AbstractCharacter

/**
 * Thief Class, extends from the AbstractCharacter abstract class.
 *
 * @param name    Name of the Thief
 * @param hp      Health points of the Thief
 * @param defense Defense of the Thief
 * @param weight  Weight of the Thief
 */
class Thief(name: String, hp: Int, defense: Int, weight: Int, unit_id: Int) 
  extends AbstractCharacter(name, hp, defense, weight, unit_id) {
  
}