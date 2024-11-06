package api

import model.panel.Panels
import model.units.Units
import model.units.characters.magic.{BlackMagician, IMagicCharacter, WhiteWizard}
import model.units.characters.normal.{Archer, Knight, Thief}

/**
 * Represents a target in the game that can be acted upon by various sources.
 */
trait Target extends GameObject {
  
  /**
   * Sets the weapon for the knight.
   * @param source The knight setting the weapon.
   */
  def SetWeaponByKnight(source: Knight): Unit
  
  /**
   * Sets the weapon for the archer.
   * @param source The archer setting the weapon.
   */
  def SetWeaponByArcher(source: Archer): Unit
  
  /**
   * Sets the weapon for the thief.
   * @param source The thief setting the weapon.
   */
  def SetWeaponByThief(source: Thief): Unit
  
  /**
   * Sets the weapon for the black magician.
   * @param source The black magician setting the weapon.
   */
  def SetWeaponByBlackMagician(source: BlackMagician): Unit
  
  /**
   * Sets the weapon for the white wizard.
   * @param source The white wizard setting the weapon.
   */
  def SetWeaponByWhiteWizard(source: WhiteWizard): Unit
  
  /**
   * Consumes a potion by a unit.
   * @param source The unit consuming the potion.
   */
  def ConsumePotionUnits(source: Units): Unit
  
  /**
   * Consumes a potion by a magic character.
   * @param source The magic character consuming the potion.
   */
  def ConsumePotionMagicCharacter(source: IMagicCharacter): Unit
  
  /**
   * Receives an attack from a unit.
   * @param source The unit performing the attack.
   */
  def receiveAttack(source: Units): Unit
  
  /**
   * Receives a meteorite attack from a magic character.
   * @param source The magic character performing the meteorite attack.
   */
  def receiveMeteorite(source: IMagicCharacter): Unit
  
  /**
   * Receives a thunder attack from a magic character.
   * @param source The magic character performing the thunder attack.
   */
  def receiveThunder(source: IMagicCharacter): Unit
  
  /**
   * Receives a recovery action from a magic character.
   * @param source The magic character performing the recovery action.
   */
  def receiveRecovery(source: IMagicCharacter): Unit
  
  /**
   * Receives a purification action from a magic character.
   * @param source The magic character performing the purification action.
   */
  def receivePurification(source: IMagicCharacter): Unit
  
  /**
   * Receives a move action from a unit.
   * @param source The unit performing the move action.
   * @param origin The panel from which the unit is moving.
   */
  def receiveMove(source: Units, origin: Panels): Unit
  
  /**
   * Handles exceptions specific to the Target.
   */
  def DD_exceptionsTarget(): Unit
}
