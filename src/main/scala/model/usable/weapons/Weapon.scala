package model.usable.weapons

import model.units.characters.ICharacter
import model.usable.Usable

/**
 * Trait that represents a weapon in the game. A weapon can be equipped by a character and has attributes
 * such as attack power and weight.
 */
trait Weapon extends Usable {
  protected val attack: Int                  // The attack power of the weapon.
  protected val weight: Int                  // The weight of the weapon.
  protected var owner: ICharacter             // The character that currently owns the weapon.

  /**
   * Getter for the attack power of the weapon.
   * @return The attack power of the weapon.
   */
  def getWeaponAttack: Int

  /**
   * Getter for the weight of the weapon.
   * @return The weight of the weapon.
   */
  def getWeaponWeight: Int

  /**
   * Getter for the owner of the weapon.
   * @return The character that currently owns the weapon.
   */
  def getOwner: ICharacter
}

