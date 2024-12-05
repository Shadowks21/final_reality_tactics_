package model.factory.iunit

import model.units.characters.magic.BlackMage

/**
 * BlackMageFactory is a factory for creating BlackMage objects. Values are set to the default values to simplify to initialize.
 * @param name Name of the BlackMage
 * @param hp Hit points of the BlackMage
 * @param defense Defense of the BlackMage
 * @param weight Weight of the BlackMage
 * @param mana Mana of the BlackMage
 */
class BlackMageFactory(val name: String = "Wizard", val hp: Int = 600, val defense: Int = 130, val weight: Int = 120, val mana: Int = 500) extends AbstractIUnitFactory[BlackMage] {
  
  /**
   * Creates a new BlackMage with the values of the factory.
   * @return A new BlackMage with the values of the factory
   */
  override def create(): BlackMage = {
    new BlackMage(name, hp, defense, weight, mana, counterId.nextCounterId)
  }
}
