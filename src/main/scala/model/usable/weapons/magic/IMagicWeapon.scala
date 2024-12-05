package model.usable.weapons.magic

import model.usable.weapons.Weapon

/**
 * Trait that represents a magical weapon in the game. This trait extends the Weapon trait
 * by adding an attribute for magical attack power.
 */
trait IMagicWeapon extends Weapon {

  /**
   * The magical attack power of the weapon
   */
  protected var magic_attack: Int
  /**
   * Obtains the magicDamage of the weapon
   *
   * @return the magicDamage of the weapon
   */
  def getMagicAttack: Int
}
