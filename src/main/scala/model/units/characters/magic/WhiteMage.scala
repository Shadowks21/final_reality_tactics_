package model.units.characters.magic
import api.Target
import model.actions.IAction
import model.actions.withoutusable.{Attack, Move}
import model.actions.withoutusable.spell.{Purification, Recovery}
import model.actions.withusable.{ConsumePotion, SetWeapon}
import model.factory.usable.UsableFactory
import model.factory.usable.potion.{HealingFactory, MagicForceFactory, ManaFactory, StrengthFactory}
import model.factory.usable.weapon.{BowFactory, StaffFactory, WandFactory}
import model.usable.Usable

/**
 * Class representing a White Wizard in the game.
 *
 * @param name Name of the White Wizard.
 * @param hp Health points of the White Wizard.
 * @param defense Defense of the White Wizard.
 * @param weight Weight of the White Wizard.
 * @param unit_id Unique identifier for the White Wizard.
 * @param mana Mana points of the White Wizard.
 */
class WhiteMage(name: String, hp: Int, defense: Int, weight: Int, mana: Int, unit_id: Int) extends MagicCharacter(name, hp, defense, weight, mana, unit_id) {
  
  /**
   * doAction method. This method receives an action and a target and executes the action on the target by a white wizard.
   * @param action The action to be executed
   * @param target The target of the action
   */
  override def doAction(action: IAction, target: Target): Unit = {
    positiveHP()
    action.doActionByWhiteWizard(target, this)
  }
  
  /**
   * List of actions that a White Wizard can perform.
   */
  override val actions: List[IAction] = List(
    Move("Move", 2),
    Attack("Attack", 4),
    ConsumePotion("Consume Potion", 5),
    SetWeapon("Set Weapon", 6),
    Purification("Purification", 8),
    Recovery("Recovery", 9)
  )

  /**
   * Creates a new usable item using the provided factory and adds it to the character's inventory.
   *
   * @param factory The factory used to create the usable item.
   * @tparam S The type of usable item to be created.
   * @return The created usable item.
   */
  override def createUsable[S <: Usable](factory: UsableFactory[S]): S = {
    factory match {
      case factory: BowFactory =>
        val bow = factory.create()
        addToInventory(List(bow))
        bow
      case factory: WandFactory =>
        val wand = factory.create()
        addToInventory(List(wand))
        wand
      case factory: StaffFactory =>
        val staff = factory.create()
        addToInventory(List(staff))
        staff
      case factory: HealingFactory =>
        val healing = factory.create()
        addToInventory(List(healing))
        healing
      case factory: MagicForceFactory =>
        val magicForce = factory.create()
        addToInventory(List(magicForce))
        magicForce
      case factory: ManaFactory =>
        val mana = factory.create()
        addToInventory(List(mana))
        mana
      case factory: StrengthFactory =>
        val strength = factory.create()
        addToInventory(List(strength))
        strength
      case _ => invalidFactoryType()
    }
  }
}

