package model.usable.potions
import model.units.Units
import model.units.characters.ICharacter
import model.units.characters.magic.IMagicCharacter


/**
 * Class representing a Mana potion in the game. This potion can be consumed by magic characters 
 * to restore a portion of their mana points.
 *
 * @param name The name of the potion.
 * @param usable_id The unique identifier for the potion.
 */
class Mana(name: String, usable_id: Int) extends AbstractPotion(name, usable_id) {

  /**
   * Consumes the potion for a magic character, restoring 30% of their maximum mana points.
   *
   * @param source The magic character consuming the potion.
   */
  override def ConsumePotionMagicCharacter(source: IMagicCharacter): Unit = {
    source.setMana((source.getMaxMana * 0.30).toInt + source.getCharacterMana)
  }

  /**
   * Throws an exception indicating that non-magic units cannot use this potion.
   *
   * @param source The unit attempting to consume the potion.
   */
  override def ConsumePotionUnits(source: Units): Unit = cantUseThisPotion()
}
