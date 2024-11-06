package model.usable.weapons.common

import model.units.characters.ICharacter
import model.units.characters.magic.{BlackMagician, WhiteWizard}
import model.units.characters.normal.{Archer, Knight, Thief}
import model.usable.weapons.AbstractWeapon

/**
 * Class representing a Dagger weapon in the game. This class extends the AbstractWeapon class
 * and provides the specific implementation for a dagger.
 *
 * @param name The name of the dagger.
 * @param attack The attack power of the dagger.
 * @param weight The weight of the dagger.
 * @param owner The character that currently owns the dagger.
 * @param usable_id The unique identifier for the dagger.
 */
class Dagger(name: String, attack: Int, weight: Int, owner: Option[ICharacter], usable_id: Int) extends CommonWeapon(name, attack, weight, owner, usable_id) {
  
  /**
   * Sets the dagger for a Knight.
   * @param source The Knight setting the weapon.
   */
  override def SetWeaponByKnight(source: Knight): Unit = {
    setOwner(source)
    source.setWeapon(this)
  }
  
  /**
   * Throws an exception indicating that an Archer cannot equip the dagger.
   * @param source The Archer attempting to equip the dagger.
   */
  override def SetWeaponByArcher(source: Archer): Unit = cantEquipWeapon()

  /**
   * Sets the dagger for a Thief.
   * @param source The Thief setting the weapon.
   */
  override def SetWeaponByThief(source: Thief): Unit = {
    setOwner(source)
    source.setWeapon(this)
  }

  /**
   * Throws an exception indicating that a White Wizard cannot equip the dagger.
   * @param source The White Wizard attempting to equip the dagger.
   */
  override def SetWeaponByWhiteWizard(source: WhiteWizard): Unit =  cantEquipWeapon()
  
  /**
   * Sets the dagger for a Black Magician.
   * @param source The Black Magician setting the weapon.
   */
  override def SetWeaponByBlackMagician(source: BlackMagician): Unit = {
    setOwner(source)
    source.setWeapon(this)
  }
}

