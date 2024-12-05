package model.factory.usable.weapon

import model.factory.usable.AbstractUsableFactory
import model.usable.weapons.common.Dagger

/**
 * DaggerFactory is a factory for creating Dagger objects. The values are set to default values for simplify the initialization.
 * @param name Name of the Dagger
 * @param attack Attack power of the Dagger
 * @param weight Weight of the Dagger
 */
class DaggerFactory(val name: String = "Daggers", val attack: Int = 50, val weight: Int = 10) extends AbstractUsableFactory[Dagger] {
  
  /**
   * Create a new Dagger object.
   *  @return New Dagger object
   */
  override def create(): Dagger = {
      new Dagger(name, attack, weight, None, counterId.nextCounterId)
  }
}
