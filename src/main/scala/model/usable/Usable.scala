package model.usable

import api.GameObject

/**
 * Trait that represents an item that can be used in the game, such as potions and weapons.
 */
trait Usable extends GameObject {
  protected val name: String         // The name of the usable item.
  protected val usable_id: Int       // The unique identifier for the usable item.

  /**
   * Getter for the name of the usable item.
   * @return The name of the usable item.
   */
  def getUsableName: String
}

