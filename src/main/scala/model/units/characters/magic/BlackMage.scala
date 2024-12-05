package model.units.characters.magic
import api.Target
import model.actions.IAction
import model.actions.withoutusable.{Attack, Move}
import model.actions.withoutusable.spell.{Meteorite, Thunder}
import model.actions.withusable.{ConsumePotion, SetWeapon}
import model.factory.usable.UsableFactory
import model.factory.usable.potion.{HealingFactory, MagicForceFactory, ManaFactory, StrengthFactory}
import model.factory.usable.weapon.{DaggerFactory, StaffFactory, WandFactory}
import model.usable.Usable

/**
 * Class representing a Black Magician character in the game. Extends the MagicCharacter class to inherit
 * attributes and behaviors specific to magical characters.
 *
 * @param name The name of the Black Magician.
 * @param hp The health points of the Black Magician.
 * @param defense The defense points of the Black Magician.
 * @param weight The weight of the Black Magician.
 * @param unit_id The unique identifier of the Black Magician.
 * @param mana The mana points of the Black Magician.
 */
class BlackMage(name: String, hp: Int, defense: Int, weight: Int, mana: Int, unit_id: Int) extends MagicCharacter(name, hp, defense, weight, mana, unit_id) {

  /**
   * doAction method. This method receives an action and a target and executes the action on the target by a black magician.
   * @param action The action to be executed
   * @param target The target of the action
   */
  override def doAction(action: IAction, target: Target): Unit = {
    positiveHP()
    action.doActionByBlackMagician(target, this)
  }
  
  /**
   * List of actions that a Black Magician can perform.
   */
  override val actions: List[IAction] = List(
    Move("Move", 2),
    Attack("Attack", 4),
    ConsumePotion("Consume Potion", 5),
    SetWeapon("Set Weapon", 6),
    Meteorite("Meteorite", 3),
    Thunder("Thunder", 7)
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
      case factory: DaggerFactory =>
        val dagger = factory.create()
        addToInventory(List(dagger))
        dagger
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


