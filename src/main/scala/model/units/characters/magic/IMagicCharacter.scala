package model.units.characters.magic

import model.units.characters.ICharacter

/**
 * Trait representing a magical character in the game. Inherits from the ICharacter trait.
 * This trait adds functionality for managing mana, which is specific to magical characters.
 */
trait IMagicCharacter extends ICharacter {

  /**
   * Getter for the character's mana points.
   * @return The mana points of the magical character.
   */
  def getCharacterMana: Int
}

