package model.actions.withoutusable.spell

import api.Target
import model.actions.withoutusable.ActionWithOutUsable
import model.exceptions.{NotMagic, NotSourceForThisAction, NotWeaponEquipped}
import model.units.characters.magic.IMagicCharacter
import model.units.{Enemies, Units}
import model.units.characters.normal.{Archer, Knight, Thief}

/**
 * Abstract class representing spells in the game. This class extends the ActionWithOutUsable abstract class
 * and provides a basic implementation for spell-related actions.
 *
 * @param name The name of the spell.
 * @param action_id The unique identifier for the spell.
 */
abstract class Spells(name: String, action_id: Int) extends ActionWithOutUsable(name, action_id) {
  
  /**
   * Checks if the source has enough mana to perform the spell.
   *
   * @param source The magic character attempting to perform the spell.
   */
  protected def NoEnoughMana(source: IMagicCharacter): Unit
  
  /**
   * Throws an exception indicating that the unit cannot perform this spell.
   */
  private def CantDoSpell(): Unit = {
    throw new NotSourceForThisAction("This unit can't do this spell")
  }

  /**
   * Checks if the source has a weapon equipped.
   *
   * @param source The magic character attempting to perform the spell.
   * @throws NotWeaponEquipped if the source does not have a weapon equipped.
   */
  protected def weaponRequired(source: IMagicCharacter): Unit = {
    if (source.getWeapon.isEmpty) throw new NotWeaponEquipped
  }
  
  /**
   * Checks if the source has a magic weapon equipped.
   *
   * @param source The magic character attempting to perform the spell.
   * @throws NotMagic if the source does not have a magic weapon equipped.
   */
  protected def magicWeaponRequired(source: IMagicCharacter): Unit = {
    if (!source.getWeapon.get.isMagic) throw new NotMagic("Is required a magic weapon to do this spell")
  }
  
  /**
   * Throws an exception indicating that a knight cannot perform spells.
   *
   * @param target The target of the spell.
   * @param source The knight attempting to perform the spell.
   */
  override def doActionByKnight(target: Target, source: Knight): Unit = CantDoSpell()

  /**
   * Throws an exception indicating that an archer cannot perform spells.
   *
   * @param target The target of the spell.
   * @param source The archer attempting to perform the spell.
   */
  override def doActionByArcher(target: Target, source: Archer): Unit = CantDoSpell()

  /**
   * Throws an exception indicating that a thief cannot perform spells.
   *
   * @param target The target of the spell.
   * @param source The thief attempting to perform the spell.
   */
  override def doActionByThief(target: Target, source: Thief): Unit = CantDoSpell()

  /**
   * Throws an exception indicating that enemies cannot perform spells.
   *
   * @param target The target of the spell.
   * @param source The enemies attempting to perform the spell.
   */
  override def doActionByEnemies(target: Target, source: Enemies): Unit = CantDoSpell()

  /**
   * Throws an exception indicating that this action is not a move action.
   *
   * @param target The target of the move action.
   * @param source The unit attempting to move.
   */
  override def doMoveByUnit(target: Target, source: Units): Unit = {
    throw Exception("This action is not the move action")
  }
}
