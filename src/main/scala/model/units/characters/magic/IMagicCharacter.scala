package model.units.characters.magic

import model.units.characters.ICharacter

/**
 * Trait representing a magical character in the game. Inherits from the ICharacter trait.
 * This trait adds functionality for managing mana, which is specific to magical characters.
 */
trait IMagicCharacter extends ICharacter {
  
  /**
   * The mana points of the magical character.
   */
  var mana: Int
  
  /**
   * The maximum mana points of the magical character.
   */
  protected val max_mana: Int

  /**
   * Indicates whether the character has used a power-up.
   */
  var usedPowerUp: Boolean
  
  /**
   * Getter for the character's mana points.
   * @return The mana points of the magical character.
   */
  def getCharacterMana: Int

  /**
   * Setter for the character's mana points.
   *
   * @param m The new mana points of the character.
   */
  def setMana(m: Int): Unit
  
  /**
   * Getter for the maximum mana points of the character.
   * @return The maximum mana points of the character.
   */
  def getMaxMana: Int

  /**
   * Getter for the used power-up status.
   * @return True if the character has used a power-up, false otherwise.
   */
  def getUsedPowerUp: Boolean

  /**
   * Setter for the used power-up status.
   * @param b The new status of the used power-up.
   */
  def setUsedPowerUp(b: Boolean): Unit
  
  /**
   * Getter for the current magic damage.
   * @return The current magic damage.
   */
  def getCurrentMD: Int

  /**
   * Setter for the current magic damage.
   * @param mana The new magic damage.
   */
  def setCurrentMD(mana: Int): Unit
  
  /**
   * Resets the magic damage to the weapon's mana value and sets usedPowerUp to false.
   */
  def resetMD(): Unit
}

