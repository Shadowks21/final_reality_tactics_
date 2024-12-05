package model.factory.usable.potion

import model.factory.usable.AbstractUsableFactory
import model.usable.potions.MagicForce

/**
 * MagicForceFactory is a factory for creating MagicForce objects.
 * @param name Name of the MagicForce object
 */
class MagicForceFactory(val name: String = "Magic Force Potion") extends AbstractUsableFactory[MagicForce] {

  /**
   * Creates a MagicForce object.
   *  @return New MagicForce object.
   */
    def create(): MagicForce = {
        new MagicForce(name, counterId.nextCounterId)
    }
}