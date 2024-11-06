package model.actions.withoutusable.spell

import api.Target
import model.exceptions.NotSourceForThisAction
import model.units.characters.magic.WhiteWizard

/**
 * Abstract class representing black spells in the game. This class extends the Spells abstract class
 * and provides a basic implementation for black magic-related actions.
 *
 * @param name The name of the black spell.
 * @param action_id The unique identifier for the black spell.
 */
abstract class BlackSpells(name: String, action_id: Int) extends Spells(name, action_id) {
  
  /**
   * Throws an exception indicating that a white wizard cannot perform black magic.
   *
   * @param target The target of the black spell.
   * @param source The white wizard attempting to perform the black spell.
   */
  override def doActionByWhiteWizard(target: Target, source: WhiteWizard): Unit = throw new NotSourceForThisAction("A white wizard can't use black magic")
  
}
