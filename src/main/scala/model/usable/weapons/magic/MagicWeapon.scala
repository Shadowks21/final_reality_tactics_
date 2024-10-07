package model.usable.weapons.magic

import model.units.characters.ICharacter
import model.usable.weapons.AbstractWeapon

/**
 * Abstract class representing a magical weapon in the game. This class extends the AbstractWeapon class 
 * by adding an attribute for magical attack power.
 *
 * @param name The name of the magical weapon.
 * @param attack The physical attack power of the weapon.
 * @param weight The weight of the weapon.
 * @param owner The character that currently owns the weapon.
 * @param usable_id The unique identifier for the weapon.
 * @param magic_attack The magical attack power of the weapon.
 */
abstract class MagicWeapon(name: String,
                           attack: Int,
                           weight: Int,
                           owner: ICharacter,
                           usable_id: Int,
                           private var magic_attack: Int)
  extends AbstractWeapon(name, attack, weight, owner, usable_id) {

  /**
   * Getter for the magical attack power of the weapon.
   * @return The magical attack power.
   */
  def getWeaponMana: Int = magic_attack
}

