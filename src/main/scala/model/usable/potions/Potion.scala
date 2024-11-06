package model.usable.potions

import api.Target
import model.usable.Usable

/**
 * Trait that represents a potion in the game. A potion is a type of usable item that can be consumed 
 * by a character to gain effects such as healing or get mana points.
 */
trait Potion extends Usable with Target{
  
}
