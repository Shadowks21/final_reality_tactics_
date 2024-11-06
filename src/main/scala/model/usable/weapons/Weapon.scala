package model.usable.weapons

import api.Target
import model.units.characters.ICharacter
import model.usable.Usable

/**
 * Trait that represents a weapon in the game. A weapon can be equipped by a character and has attributes
 * such as attack power and weight.
 */
trait Weapon extends Usable with Target{
  /**
   * The attack power of the weapon.
   */
  protected val attack: Int                  // The attack power of the weapon.
  /**
   * The weight of the weapon.
   */
  protected val weight: Int                  // The weight of the weapon.
  /**
   * The owner of the weapon.
   */
  protected var owner: Option[ICharacter]    // The character that currently owns the weapon.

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
  def getOwner: Option[ICharacter]

  /**
   * Setter for the owner of the weapon.
   * @param o The new owner of the weapon.
   */
  def setOwner(o: ICharacter): Unit

  /**
   * Identify if the weapon is magical or not
   * @return true if the weapon is magical, false otherwise
   */
  def isMagic: Boolean

  /**
   * Obtains the magicDamage of the weapon
   * @return the magicDamage of the weapon
   */
  def getWeaponMana: Int
}

