package model.usable.weapons.common

import api.Target
import model.units.characters.ICharacter
import model.units.characters.magic.{BlackMagician, WhiteWizard}
import model.units.characters.normal.{Archer, Knight, Thief}
import model.usable.weapons.AbstractWeapon

/**
 * Class representing a Sword weapon in the game. This class extends the AbstractWeapon class
 * and provides the specific implementation for a sword.
 *
 * @param name The name of the sword.
 * @param attack The attack power of the sword.
 * @param weight The weight of the sword.
 * @param owner The character that currently owns the sword.
 * @param usable_id The unique identifier for the sword.
 */
class Sword(name: String, attack: Int, weight: Int, owner: Option[ICharacter], usable_id: Int) extends CommonWeapon(name, attack, weight, owner, usable_id) {

  /**
   * Sets the weapon for a Knight.
   * @param source The Knight setting the weapon.
   */
  override def SetWeaponByKnight(source: Knight): Unit = {
    setOwner(source)
    source.setWeapon(this)
  }
  
  /**
   * Sets the weapon for an Archer.
   * @param source The Archer setting the weapon.
   */
  override def SetWeaponByArcher(source: Archer): Unit = {
    setOwner(source)
    source.setWeapon(this)
  }
  
  /**
   * Sets the weapon for a Thief.
   * @param source The Thief setting the weapon.
   */
  override def SetWeaponByThief(source: Thief): Unit = {
    setOwner(source)
    source.setWeapon(this)
  }
  
  /**
   * Throws an exception indicating that a White Wizard cannot equip this weapon.
   * @param source The White Wizard attempting to equip the weapon.
   */
  override def SetWeaponByWhiteWizard(source: WhiteWizard): Unit = cantEquipWeapon()
  
  /**
   * Throws an exception indicating that a Black Magician cannot equip this weapon.
   * @param source The Black Magician attempting to equip the weapon.
   */
  override def SetWeaponByBlackMagician(source: BlackMagician): Unit = cantEquipWeapon()
}

