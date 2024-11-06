package model.usable.potions
import model.units.Units
import model.units.characters.ICharacter
import model.units.characters.magic.IMagicCharacter


/**
 * Class representing a Healing potion in the game. This potion can be consumed by both magic characters 
 * and regular units to restore a portion of their health points.
 *
 * @param name The name of the potion.
 * @param usable_id The unique identifier for the potion.
 */
class Healing(name: String, usable_id: Int) extends AbstractPotion(name, usable_id) {

  /**
   * Consumes the potion for a magic character, restoring 20% of their maximum health points.
   *
   * @param source The magic character consuming the potion.
   */
  override def ConsumePotionMagicCharacter(source: IMagicCharacter): Unit = 
    source.setHp((source.getMaxHp * 0.20).toInt + source.getUnitHp)

  /**
   * Consumes the potion for a regular unit, restoring 20% of their maximum health points.
   *
   * @param source The unit consuming the potion.
   */
  override def ConsumePotionUnits(source: Units): Unit = 
    source.setHp((source.getMaxHp * 0.20).toInt + source.getUnitHp)
}