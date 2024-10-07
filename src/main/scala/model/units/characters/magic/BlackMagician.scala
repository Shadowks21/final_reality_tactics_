package model.units.characters.magic

/**
 * Class representing a Black Magician character in the game. Extends the MagicCharacter class to inherit
 * attributes and behaviors specific to magical characters.
 *
 * @param name The name of the Black Magician.
 * @param hp The health points of the Black Magician.
 * @param defense The defense points of the Black Magician.
 * @param weight The weight of the Black Magician.
 * @param unit_id The unique identifier of the Black Magician.
 * @param mana The mana points of the Black Magician.
 */
class BlackMagician(name: String, hp: Int, defense: Int, weight: Int, unit_id: Int, mana: Int)
  extends MagicCharacter(name, hp, defense, weight, unit_id, mana) {

}


