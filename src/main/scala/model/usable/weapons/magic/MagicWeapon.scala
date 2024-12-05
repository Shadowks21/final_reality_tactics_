package model.usable.weapons.magic

import model.units.characters.ICharacter
import model.usable.weapons.{AbstractWeapon, Weapon}

import java.util.Objects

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
abstract class MagicWeapon(name: String, attack: Int, weight: Int, protected var magic_attack: Int, owner: Option[ICharacter], usable_id: Int) extends AbstractWeapon(name, attack, weight, owner, usable_id) with IMagicWeapon {

  /**
   * Getter for the magical attack power of the weapon.
   * @return The magical attack power.
   */
  override def getMagicAttack: Int = magic_attack

  /**
   * Computes the hash code for the weapon based on its attributes.
   *
   * @return The computed hash code.
   */
  override def hashCode(): Int = Objects.hash(name, attack, weight, magic_attack, owner, usable_id)
  
}

