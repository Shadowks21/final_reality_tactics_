package model.usable.weapons.common

import model.units.characters.ICharacter
import model.usable.weapons.AbstractWeapon

abstract class CommonWeapon(name: String, attack: Int, weight: Int, owner: Option[ICharacter], usable_id: Int) extends AbstractWeapon(name, attack, weight, owner, usable_id){
  
  /**
   * Indicates whether the weapon is magical.
   * @return False, as common weapons are not magical.
   */
  override def isMagic: Boolean = false
  
  /**
   * Gets the mana of the weapon.
   * @throws Exception Always throws an exception because common weapons are not magical.
   */
  override def getWeaponMana: Int = throw Exception("A common weapon is not magical")
}
