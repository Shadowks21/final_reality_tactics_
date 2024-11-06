package model.actions.withusable
import api.Target
import model.units.Enemies
import model.units.characters.magic.{BlackMagician, WhiteWizard}
import model.units.characters.normal.{Archer, Knight, Thief}

/**
 * Represents an action for consuming a potion during the game.
 * Extends the ActionWithUsable class, inheriting its behavior for managing usable objects like potions.
 *
 * @param name The name of the action.
 * @param action_id The unique identifier for the action.
 */
class ConsumePotion(name: String, action_id: Int) extends ActionWithUsable(name, action_id) {

  /**
   * Performs the action of consuming a potion by enemies.
   *
   * @param target The target of the action.
   * @param source The enemies performing the action.
   */
  override def doActionByEnemies(target: Target, source: Enemies): Unit = target.ConsumePotionUnits(source)

  /**
   * Performs the action of consuming a potion by a knight.
   *
   * @param target The target of the action.
   * @param source The knight performing the action.
   */
  override def doActionByKnight(target: Target, source: Knight): Unit = target.ConsumePotionUnits(source)

  /**
   * Performs the action of consuming a potion by an archer.
   *
   * @param target The target of the action.
   * @param source The archer performing the action.
   */
  override def doActionByArcher(target: Target, source: Archer): Unit = target.ConsumePotionUnits(source)

  /**
   * Performs the action of consuming a potion by a thief.
   *
   * @param target The target of the action.
   * @param source The thief performing the action.
   */
  override def doActionByThief(target: Target, source: Thief): Unit = target.ConsumePotionUnits(source)

  /**
   * Performs the action of consuming a potion by a white wizard.
   *
   * @param target The target of the action.
   * @param source The white wizard performing the action.
   */
  override def doActionByWhiteWizard(target: Target, source: WhiteWizard): Unit = target.ConsumePotionMagicCharacter(source)

  /**
   * Performs the action of consuming a potion by a black magician.
   *
   * @param target The target of the action.
   * @param source The black magician performing the action.
   */
  override def doActionByBlackMagician(target: Target, source: BlackMagician): Unit = target.ConsumePotionMagicCharacter(source)
}


