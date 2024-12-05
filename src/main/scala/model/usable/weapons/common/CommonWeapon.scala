package model.usable.weapons.common

import model.units.characters.ICharacter
import model.usable.weapons.{AbstractWeapon, Weapon}

import java.util.Objects

/**
 * Abstract class representing a common weapon in the game. This class extends the AbstractWeapon class and provides
 * common implementation for hashCode for commons weapons.
 * @param name The name of the weapon.
 * @param attack The attack power of the weapon.
 * @param weight The weight of the weapon.
 * @param owner The character that currently owns the weapon.
 * @param usable_id The unique identifier for the weapon.
 */
abstract class CommonWeapon(name: String, attack: Int, weight: Int, owner: Option[ICharacter], usable_id: Int) extends AbstractWeapon(name, attack, weight, owner, usable_id) with ICommonWeapon {

  /**
   * Computes the hash code for the weapon based on its attributes.
   *
   * @return The computed hash code.
   */
  override def hashCode(): Int = Objects.hash(name, attack, weight, owner, usable_id)
  
}
