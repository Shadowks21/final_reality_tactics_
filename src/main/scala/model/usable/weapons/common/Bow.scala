package model.usable.weapons.common

import model.units.characters.ICharacter
import model.units.characters.magic.{BlackMagician, WhiteWizard}
import model.units.characters.normal.{Archer, Knight, Thief}
import model.usable.weapons.AbstractWeapon


/**
 * Class representing a Bow weapon in the game. This class extends the AbstractWeapon class
 * and provides the specific implementation for a bow.
 *
 * @param name The name of the bow.
 * @param attack The attack power of the bow.
 * @param weight The weight of the bow.
 * @param owner The character that currently owns the bow.
 * @param usable_id The unique identifier for the bow.
 */
class Bow(name: String, attack: Int, weight: Int, owner: Option[ICharacter], usable_id: Int) extends CommonWeapon(name, attack, weight, owner, usable_id) {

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
   * @param source The archer setting the weapon.
   */
  override def SetWeaponByArcher(source: Archer): Unit = {
    setOwner(source)
    source.setWeapon(this)
  }

  /**
   * Throws an exception indicating that a Thief cannot equip the weapon.
   * @param source The thief setting the weapon.
   */
  override def SetWeaponByThief(source: Thief): Unit = cantEquipWeapon()

  /**
   * Sets the weapon for a White Wizard.
   * @param source The white wizard setting the weapon.
   */
  override def SetWeaponByWhiteWizard(source: WhiteWizard): Unit = {
    setOwner(source)
    source.setWeapon(this)
  }

  /**
   * Throws an exception indicating that a Black Magician cannot equip the weapon.
   * @param source The black magician setting the weapon.
   */
  override def SetWeaponByBlackMagician(source: BlackMagician): Unit = cantEquipWeapon()
}

