package model.usable.weapons.magic

import model.units.characters.ICharacter
import model.units.characters.magic.{BlackMagician, WhiteWizard}
import model.units.characters.normal.{Archer, Knight, Thief}

/**
 * Class representing a Staff weapon in the game. This class extends the MagicWeapon class
 * and provides the specific implementation for a staff, which includes both physical and magical 
 * attack capabilities.
 *
 * @param name The name of the staff.
 * @param attack The physical attack power of the staff.
 * @param weight The weight of the staff.
 * @param owner The character that currently owns the staff.
 * @param usable_id The unique identifier for the staff.
 * @param magic_attack The magical attack power of the staff.
 */
class Staff(name: String, attack: Int, weight: Int, owner: Option[ICharacter], usable_id: Int, magic_attack: Int) extends MagicWeapon(name, attack, weight, owner, usable_id, magic_attack) {

  /**
   * Throws an exception indicating that a Knight cannot equip the staff.
   * @param source The Knight attempting to equip the staff.
   */
  override def SetWeaponByKnight(source: Knight): Unit = cantEquipWeapon()
  
  /**
   * Throws an exception indicating that an Archer cannot equip the staff.
   * @param source The Archer attempting to equip the staff.
   */
  override def SetWeaponByArcher(source: Archer): Unit = cantEquipWeapon()
  
  /**
   * Throws an exception indicating that a Thief cannot equip the staff.
   * @param source The Thief attempting to equip the staff.
   */
  override def SetWeaponByThief(source: Thief): Unit = cantEquipWeapon()
  
  /**
   * Sets the staff for a White Wizard.
   * @param source The White Wizard equipping the staff.
   */
  override def SetWeaponByWhiteWizard(source: WhiteWizard): Unit = {
    setOwner(source)
    source.setWeapon(this)
  }
  
  /**
   * Sets the staff for a Black Magician.
   * @param source The Black Magician equipping the staff.
   */
  override def SetWeaponByBlackMagician(source: BlackMagician): Unit = {
    setOwner(source)
    source.setWeapon(this)
  }
}

