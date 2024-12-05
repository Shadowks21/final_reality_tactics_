package model.actions.withoutusable

import api.Target
import model.actions.withusable.ActionWithUsable
import model.exceptions.NotWeaponEquipped
import model.units.characters.ICharacter
import model.units.characters.magic.{BlackMage, WhiteMage}
import model.units.characters.normal.{Archer, Knight, Thief}
import model.units.{Enemy, IUnit}

/** Represents an attack action in the game. Extends the ActionWithUsable class,
  * inheriting its behavior for managing usable objects, such as weapons or
  * abilities, during an attack.
  *
  * @param name
  *   The name of the attack action.
  * @param action_id
  *   The unique identifier for the attack action.
  */
class Attack(name: String, action_id: Int) extends ActionWithOutUsable(name, action_id) {

  /** Checks if the source character has a weapon equipped. Throws a
    * NotWeaponEquipped exception if no weapon is equipped.
    *
    * @param source
    *   The character to check for a weapon.
    * @throws NotWeaponEquipped
    *   if the character has no weapon equipped.
    */
  private def NotWeaponEquipped(source: ICharacter): Unit = {
    if (source.getWeapon.isEmpty) throw new NotWeaponEquipped
  }

  /** Performs an attack action by a character on a target. Ensures the
    * character has a weapon equipped before attacking.
    *
    * @param target
    *   The target to be attacked.
    * @param source
    *   The character performing the attack.
    * @throws NotWeaponEquipped
    *   if the character has no weapon equipped.
    */
  private def AttackByCharacters(target: Target, source: ICharacter): Unit = {
    NotWeaponEquipped(source)
    target.receiveAttack(source)
  }

  /** Performs an attack action by enemies on a target.
    *
    * @param target
    *   The target to be attacked.
    * @param source
    *   The enemies performing the attack.
    */
  override def doActionByEnemies(target: Target, source: Enemy): Unit =
    target.receiveAttack(source)

  /** Performs an attack action by a knight on a target. Ensures the knight has
    * a weapon equipped before attacking.
    *
    * @param target
    *   The target to be attacked.
    * @param source
    *   The knight performing the attack.
    * @throws NotWeaponEquipped
    *   if the knight has no weapon equipped.
    */
  override def doActionByKnight(target: Target, source: Knight): Unit =
    AttackByCharacters(target, source)

  /** Performs an attack action by an archer on a target. Ensures the archer has
    * a weapon equipped before attacking.
    *
    * @param target
    *   The target to be attacked.
    * @param source
    *   The archer performing the attack.
    * @throws NotWeaponEquipped
    *   if the archer has no weapon equipped.
    */
  override def doActionByArcher(target: Target, source: Archer): Unit =
    AttackByCharacters(target, source)

  /** Performs an attack action by a thief on a target. Ensures the thief has a
    * weapon equipped before attacking.
    *
    * @param target
    *   The target to be attacked.
    * @param source
    *   The thief performing the attack.
    * @throws NotWeaponEquipped
    *   if the thief has no weapon equipped.
    */
  override def doActionByThief(target: Target, source: Thief): Unit =
    AttackByCharacters(target, source)

  /** Performs an attack action by a white wizard on a target. Ensures the white
    * wizard has a weapon equipped before attacking.
    *
    * @param target
    *   The target to be attacked.
    * @param source
    *   The white wizard performing the attack.
    * @throws NotWeaponEquipped
    *   if the white wizard has no weapon equipped.
    */
  override def doActionByWhiteWizard(
      target: Target,
      source: WhiteMage
  ): Unit = AttackByCharacters(target, source)

  /** Performs an attack action by a black magician on a target. Ensures the
    * black magician has a weapon equipped before attacking.
    *
    * @param target
    *   The target to be attacked.
    * @param source
    *   The black magician performing the attack.
    * @throws NotWeaponEquipped
    *   if the black magician has no weapon equipped.
    */
  override def doActionByBlackMagician(
      target: Target,
      source: BlackMage
  ): Unit = AttackByCharacters(target, source)

  /**
   * Throw an exception because the attack action is not a move action.                                     
   * @param target The target of the move action.
   * @param source The unit attempting to move.
   */
  override def doMoveByUnit(target: Target, source: IUnit): Unit = {
    throw new Exception("This action is not the move action")
  }
}
