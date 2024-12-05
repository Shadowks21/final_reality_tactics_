package model.usable

import api.{GameObject, Target}

/**
 * Trait that represents an item that can be used in the game, such as potions and weapons.
 */
trait Usable extends GameObject with Target {
  
  /**
   * The name of the usable item.
   */
  protected val name: String
  
  /**
   * The unique identifier for the usable item.
   */
  protected val usable_id: Int

  /**
   * Getter for the name of the usable item.
   * @return The name of the usable item.
   */
  def getUsableName: String
}

