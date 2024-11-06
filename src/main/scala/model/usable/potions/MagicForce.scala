package model.usable.potions
import model.units.Units
import model.units.characters.ICharacter
import model.units.characters.magic.IMagicCharacter


/**
 * Class representing a Magic Force potion in the game. This potion can be consumed by magic characters 
 * to increase their magic defense by 50% and mark them as having used a power-up.
 *
 * @param name The name of the potion.
 * @param usable_id The unique identifier for the potion.
 */
class MagicForce(name: String, usable_id: Int) extends AbstractPotion(name, usable_id) {

  /**
   * Consumes the potion for a magic character, increasing their magic defense by 50% and marking them as having used a power-up.
   *
   * @param source The magic character consuming the potion.
   */
  override def ConsumePotionMagicCharacter(source: IMagicCharacter): Unit = {
    source.setUsedPowerUp(true)
    source.setCurrentMD((source.getCurrentMD * 1.50).toInt)
  }

  /**
   * Throws an exception indicating that non-magic units cannot use this potion.
   *
   * @param source The unit attempting to consume the potion.
   */
  override def ConsumePotionUnits(source: Units): Unit = cantUseThisPotion()
}
