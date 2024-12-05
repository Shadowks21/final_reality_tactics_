package model.factory.iunit

import model.units.characters.magic.WhiteMage

/**
 * WhiteMageFactory is a factory for creating WhiteMage objects. Values are set to the default values to simplify to initialize.
 * @param name Name of the WhiteMage
 * @param hp Hit points of the WhiteMage
 * @param defense Defense of the WhiteMage
 * @param weight Weight of the WhiteMage
 * @param mana Mana of the WhiteMage
 */
class WhiteMageFactory(val name: String = "Gogo", val hp: Int = 500, val defense: Int = 110, val weight: Int = 90, val mana: Int = 400) extends AbstractIUnitFactory[WhiteMage] {
  
  /**
   * Creates a new WhiteMage with the values of the factory.
   * @return A new WhiteMage with the values of the factory
   */
  override def create(): WhiteMage = {
    new WhiteMage(name, hp, defense, weight, mana, counterId.nextCounterId)
  }
}
