package model.units.characters

import model.factory.usable.UsableFactory
import model.units.IUnit
import model.usable.Usable
import model.usable.weapons.Weapon

/**
 * Trait for Characters, extends from the trait Units. This trait represents every character in the game.
 * Characters have a weapon and an inventory, and can set a new weapon.
 */
trait ICharacter extends IUnit {
  
  /**
   * The weapon currently equipped by the character, if any.
   */
  protected var weapon: Option[Weapon]
  
  /**
   * The list of usable items in the character's inventory.
   */
  protected var inventory: List[Usable]
  
  /**
   * The current magic damage value of the character.
   */
  protected var current_magicDamage: Int
  /**
   * Getter for the weapon. Obtains the current weapon of the character, if any.
   * @return An Option containing the weapon, or None if no weapon is equipped.
   */
  def getWeapon: Option[Weapon]

  /**
   * Getter for the inventory. Retrieves the list of usable items in the character's inventory.
   * @return A list of Usable items in the inventory.
   */
  def getInventory: List[Usable]
  
  /**
   * Setter for the weapon. Sets the weapon of the character.
   * @param w The weapon to be equipped by the character.
   */
  def setWeapon(w: Weapon): Unit

  /**
   * Setter for the inventory. Sets the inventory of the character.
   * @param i The list of usable items to be added to the inventory.
   */
  def addToInventory(i: List[Usable]): Unit

  /**
   * Creates a new instance of a usable item.
   * @param factory The factory that will create the usable item.
   * @tparam S The type of usable item to be created.
   * @return The new usable item.
   */
  def createUsable[S <: Usable](factory: UsableFactory[S]): S
}

