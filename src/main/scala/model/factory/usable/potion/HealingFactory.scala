package model.factory.usable.potion

import model.factory.usable.AbstractUsableFactory
import model.usable.potions.Healing

/**
 * HealingFactory is a factory for creating Healing objects.
 * @param name Name of the Healing object
 */
class HealingFactory(val name: String = "Heal Potion") extends AbstractUsableFactory[Healing] {
  
  /**
   * Creates a Healing object.
   * @return Healing object
   */
  def create(): Healing = {
      new Healing(name, counterId.nextCounterId)
  }
}
