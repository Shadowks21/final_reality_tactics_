package model.factory.usable.potion

import model.factory.usable.AbstractUsableFactory
import model.usable.potions.Mana

/**
 * ManaFactory is a factory for creating Mana objects.
 * @param name Name of the Mana object
 */
class ManaFactory(val name: String = "Mana Potion") extends AbstractUsableFactory[Mana] {

  /**
   * Creates a Mana object.
   *  @return New Mana object.
   */
    def create(): Mana = {
        new Mana(name, counterId.nextCounterId)
    }
}
