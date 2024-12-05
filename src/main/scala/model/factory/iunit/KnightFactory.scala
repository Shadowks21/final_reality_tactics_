package model.factory.iunit

import model.units.characters.normal.Knight

/**
 * KnightFactory is a factory for creating Knight objects. Values are set to the default values to simplify to initialize.
 * @param name Name of the Knight
 * @param hp Hit points of the Knight
 * @param defense Defense of the Knight
 * @param weight Weight of the Knight
 */
class KnightFactory(val name: String = "Setzer", val hp: Int = 1000, val defense: Int = 300, val weight: Int = 200) extends AbstractIUnitFactory[Knight] {
  
  /**
   * Creates a new Knight with the values of the factory.
   * @return A new Knight with the values of the factory
   */
  override def create(): Knight = {
    new Knight(name, hp, defense, weight, counterId.nextCounterId)
  }
}
