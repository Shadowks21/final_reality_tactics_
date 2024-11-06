package model.actions.withoutusable.spell

import api.Target
import model.exceptions.NotSourceForThisAction
import model.units.characters.magic.BlackMagician

/**
 * Abstract class representing white spells in the game. This class extends the Spells abstract class
 * and provides a basic implementation for white magic-related actions.
 *
 * @param name The name of the white spell.
 * @param action_id The unique identifier for the white spell.
 */
abstract class WhiteSpells(name: String, action_id: Int) extends Spells(name, action_id) {

  /**
   * Throws an exception indicating that a black magician cannot perform white magic.
   *
   * @param target The target of the white spell.
   * @param source The black magician attempting to perform the white spell.
   */
  override def doActionByBlackMagician(target: Target, source: BlackMagician): Unit = throw new NotSourceForThisAction("A black magician can't use white magic")
  
}
