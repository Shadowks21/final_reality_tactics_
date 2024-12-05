package model.factory.iunit

import model.units.characters.normal.Thief

/**
 * ThiefFactory is a factory for creating Thief objects. Values are set to the default values to simplify to initialize.
 * @param name Name of the Thief
 * @param hp Hit points of the Thief
 * @param defense Defense of the Thief
 * @param weight Weight of the Thief
 */
class ThiefFactory(val name: String = "Shadow", val hp: Int = 450, val defense: Int = 100, val weight: Int = 30) extends AbstractIUnitFactory[Thief] {
  
  /**
   * Creates a new Thief with the values of the factory.
   * @return A new Thief with the values of the factory
   */
  override def create(): Thief = {
    new Thief(name, hp, defense, weight, counterId.nextCounterId)
  }
}
