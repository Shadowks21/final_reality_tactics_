package model.units.characters.magic

/**
 * Class representing a White Wizard in the game.
 *
 * @param name Name of the White Wizard.
 * @param hp Health points of the White Wizard.
 * @param defense Defense of the White Wizard.
 * @param weight Weight of the White Wizard.
 * @param unit_id Unique identifier for the White Wizard.
 * @param mana Mana points of the White Wizard.
 */
class WhiteWizard(name: String, hp: Int, defense: Int, weight: Int, unit_id: Int, mana: Int)
  extends MagicCharacter(name, hp, defense, weight, unit_id, mana) {

}

