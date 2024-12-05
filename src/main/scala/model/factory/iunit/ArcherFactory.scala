package model.factory.iunit


import model.units.characters.normal.Archer

/**
 * ArcherFactory is a factory for creating Archer objects. Values are set to the default values to simplify to initialize.
 * @param name Name of the Archer
 * @param hp Hit points of the Archer
 * @param defense Defense of the Archer
 * @param weight Weight of the Archer
 */
class ArcherFactory(val name: String = "Relm", val hp: Int = 500, val defense: Int = 150, val weight: Int = 100) extends AbstractIUnitFactory[Archer] {
  
  /**
   * Creates a new Archer with the values of the factory.
   * @return A new Archer with the values of the factory
   */
  override def create(): Archer = {
    new Archer(name, hp, defense, weight, counterId.nextCounterId)
  }
}
