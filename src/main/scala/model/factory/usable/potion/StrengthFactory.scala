package model.factory.usable.potion

import model.factory.usable.AbstractUsableFactory
import model.usable.potions.Strength

/**
 * StrengthFactory is a factory for creating Strength objects.
 * @param name Name of the Strength object
 */
class StrengthFactory(val name: String = "Strength Potion") extends AbstractUsableFactory[Strength] {

  /**
   * Creates a Strength object.
   *  @return New Strength object.
   */
    def create(): Strength = {
        new Strength(name, counterId.nextCounterId)
    }
}
