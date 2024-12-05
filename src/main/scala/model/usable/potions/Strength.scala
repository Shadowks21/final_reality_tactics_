package model.usable.potions
import model.units.IUnit
import model.units.characters.ICharacter
import model.units.characters.magic.IMagicCharacter
import model.units.characters.normal.Archer


/**
 * Class representing a Strength potion in the game. This potion can be consumed by both magic characters 
 * and regular units to increase their defense by 15%.
 *
 * @param name The name of the potion.
 * @param usable_id The unique identifier for the potion.
 */
class Strength(name: String, usable_id: Int) extends AbstractPotion(name, usable_id) {
  
  /**
   * Consumes the potion for a magic character, increasing their defense by 15%.
   *
   * @param source The magic character consuming the potion.
   */
  override def ConsumePotionMagicCharacter(source: IMagicCharacter): Unit = 
    source.setDefense((source.getUnitDefense * 1.15).toInt)

  /**
   * Consumes the potion for a regular unit, increasing their defense by 15%.
   *
   * @param source The unit consuming the potion.
   */
  override def ConsumePotionUnits(source: IUnit): Unit = 
    source.setDefense((source.getUnitDefense * 1.15).toInt)
}