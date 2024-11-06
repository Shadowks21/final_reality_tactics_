package model.actions.withusable
import api.Target
import model.actions.IAction
import model.units.Enemies
import model.units.characters.magic.{BlackMagician, WhiteWizard}
import model.units.characters.normal.{Archer, Knight, Thief}
import model.usable.weapons.Weapon

/**
 * Represents an action for setting a weapon to a character.
 * Extends the ActionWithUsable class, inheriting its behavior for managing usable objects.
 *
 * @param name The name of the action.
 * @param action_id The unique identifier for the action.
 */
class SetWeapon(name: String, action_id: Int) extends ActionWithUsable(name, action_id) {
  
  override def doActionByKnight(target: Target, source: Knight): Unit = target.SetWeaponByKnight(source)

  override def doActionByArcher(target: Target, source: Archer): Unit = target.SetWeaponByArcher(source)

  override def doActionByThief(target: Target, source: Thief): Unit = target.SetWeaponByThief(source)

  override def doActionByWhiteWizard(target: Target, source: WhiteWizard): Unit = target.SetWeaponByWhiteWizard(source)

  override def doActionByBlackMagician(target: Target, source: BlackMagician): Unit = target.SetWeaponByBlackMagician(source)

  override def doActionByEnemies(target: Target, source: Enemies): Unit = source.DD_exceptionsSource()
}



