package model.usable.weapons.magic

import model.units.characters.ICharacter
import model.units.characters.magic.{BlackMagician, WhiteWizard}
import model.units.characters.normal.{Archer, Knight, Thief}


/**
 * Class representing a Wand weapon in the game. This class extends the MagicWeapon class
 * and defines the characteristics specific to a wand, which includes both physical and magical 
 * attack capabilities.
 *
 * @param name The name of the wand.
 * @param attack The physical attack power of the wand.
 * @param weight The weight of the wand.
 * @param owner The character that currently owns the wand.
 * @param usable_id The unique identifier for the wand.
 * @param magic_attack The magical attack power of the wand.
 */
class Wand(name: String, attack: Int, weight: Int, owner: Option[ICharacter], usable_id: Int, magic_attack: Int) extends MagicWeapon(name, attack, weight, owner, usable_id, magic_attack) {

  /**
   * Throws an exception indicating that a Knight cannot equip the wand.
   * @param source The Knight attempting to equip the wand.
   */
  override def SetWeaponByKnight(source: Knight): Unit = cantEquipWeapon()

  /**
   * Sets the wand for an Archer.
   * @param source The Archer equipping the wand.
   */
  override def SetWeaponByArcher(source: Archer): Unit = {
    setOwner(source)
    source.setWeapon(this)
  }

  /**
   * Throws an exception indicating that a Thief cannot equip the wand.
   * @param source The Thief attempting to equip the wand.
   */
  override def SetWeaponByThief(source: Thief): Unit = cantEquipWeapon()

  /**
   * Sets the wand for a White Wizard.
   * @param source The White Wizard equipping the wand.
   */
  override def SetWeaponByWhiteWizard(source: WhiteWizard): Unit = {
    setOwner(source)
    source.setWeapon(this)
  }

  /**
   * Sets the wand for a Black Magician.
   * @param source The Black Magician equipping the wand.
   */
  override def SetWeaponByBlackMagician(source: BlackMagician): Unit = source.setWeapon(this)
}

