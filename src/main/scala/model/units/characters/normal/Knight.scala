package model.units.characters.normal

import api.Target
import model.actions.IAction
import model.factory.usable.UsableFactory
import model.factory.usable.potion.{HealingFactory, StrengthFactory}
import model.factory.usable.weapon.{BowFactory, DaggerFactory, SwordFactory}
import model.units.characters.AbstractCharacter
import model.usable.Usable

/**
 * Knight Class, extends from the AbstractCharacter abstract class.
 *
 * @param name Name of the Knight
 * @param hp Health points of the Knight
 * @param defense Defense of the Knight
 * @param weight Weight of the Knight
 */
class Knight(name: String, hp: Int, defense: Int, weight: Int, unit_id: Int) extends AbstractCharacter(name, hp, defense, weight, unit_id) {
  
  /**
   * doAction method. This method receives an action and a target and executes the action on the target by a knight.
   * @param action The action to be executed
   * @param target The target of the action
   */
  override def doAction(action: IAction, target: Target): Unit = {
    positiveHP()
    action.doActionByKnight(target, this)
  }

  /**
   * Creates a new usable item using the provided factory and adds it to the character's inventory.
   *
   * @param factory The factory used to create the usable item.
   * @tparam S The type of usable item to be created.
   * @return The created usable item.
   */
  override def createUsable[S <: Usable](factory: UsableFactory[S]): S = {
    factory match {
      case factory: SwordFactory =>
        val sword = factory.create()
        addToInventory(List(sword))
        sword
      case factory: BowFactory =>
        val bow = factory.create()
        addToInventory(List(bow))
        bow
      case factory: DaggerFactory =>
        val dagger = factory.create()
        addToInventory(List(dagger))
        dagger
      case factory: HealingFactory =>
        val healing = factory.create()
        addToInventory(List(healing))
        healing
      case factory: StrengthFactory =>
        val strength = factory.create()
        addToInventory(List(strength))
        strength
      case _ => invalidFactoryType()
    }
  }
}
