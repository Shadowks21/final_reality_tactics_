package model.factory.usable.weapon

import model.factory.usable.AbstractUsableFactory
import model.usable.weapons.common.Sword

/**
 * SwordFactory is a factory for creating Sword objects. The values are set to default values for simplify the initialization.
 * @param name Name of the Sword
 * @param attack Attack power of the Sword
 * @param weight Weight of the Sword
 */
class SwordFactory(val name: String = "Excalibur", val attack: Int = 300, val weight: Int = 100) extends AbstractUsableFactory[Sword] {
  
  /**
   * Create a new Sword object.
   *  @return New Sword object
   */
  override def create(): Sword = {
      new Sword(name, attack, weight, None, counterId.nextCounterId)
  }
}
