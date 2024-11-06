package model.panel

import api.{GameObject, Target}
import model.exceptions.{NotNearPanel, NotTargetForThisAction}
import model.units.Units
import model.units.characters.magic.{BlackMagician, IMagicCharacter, WhiteWizard}
import model.units.characters.normal.{Archer, Knight, Thief}
import util.Json.{*, given}

import scala.collection.mutable.ArrayBuffer

/**
 * Class representing a panel in the 2D game map.
 * Each panel has a unique position defined by coordinates (x, y) 
 * and an identifier (panel_id). The panel can also hold units.
 *
 * @param x The x-coordinate of the panel.
 * @param y The y-coordinate of the panel.
 * @param panel_id The unique identifier for the panel.
 */
class Panels(private val x: Int, private val y: Int, private val panel_id: Int) extends GameObject with Target {

  private val units: ArrayBuffer[Units] = ArrayBuffer.empty // Collection of units on the panel

  /**
   * Getter for the x-coordinate of the panel.
   *
   * @return The x-coordinate of the panel.
   */
  def getX: Int = x

  /**
   * Getter for the y-coordinate of the panel.
   *
   * @return The y-coordinate of the panel.
   */
  def getY: Int = y

  /**
   * Getter for the units present on the panel.
   *
   * @return An ArrayBuffer containing the units on the panel.
   */
  def getUnits: ArrayBuffer[Units] = units

  /**
   * Checks if this panel is near another panel.
   * Two panels are considered near if they are adjacent either vertically or horizontally.
   *
   * @param panel The other panel to check for proximity.
   * @return True if the panels are adjacent, otherwise false.
   */
  def near(panel: Panels): Boolean = {
    if (((panel.x == x + 1 || panel.x == x - 1) && panel.y == y) || (panel.x == x && (panel.y == y + 1 || panel.y == y - 1))) true
    else false
  }

  /**
   * Adds a unit to the panel.
   * If the unit is already in another panel, an exception is thrown.
   *
   * @param unit The unit to be added to the panel.
   * @throws Exception if the unit is already in a panel.
   */
  def addUnitToPanel(unit: Units): Unit = {
    if (unit.getPanel.isDefined) {
      throw Exception("The unit is already in a panel")
    }
    else {
      units.append(unit)
      unit.setPanel(Some(this))
    }
  }

  /**
   * Removes a unit from the panel. Is important to notice that the unit must be in the panel.
   *
   * @param unit unit to be removed from the panel.
   */
  private def removeUnit(unit: Units): Unit = {
    units.remove(units.indexOf(unit))
    unit.setPanel(None)
  }

  /**
   * Getter for the panel's unique identifier.
   *
   * @return The panel ID as a string.
   */
  override def id: String = panel_id.toString

  /**
   * Converts the panel's data, including its coordinates and units, into a JSON object representation.
   *
   * @return A JSON object containing the panel's ID, coordinates, and units.
   */
  override def toJson: JsObj = {
    JsObj(
      "id" -> id,
      "x" -> x,
      "y" -> y,
      "storage" -> JsArr(units.map(_.toJson))
    )
  }

  /**
   * Handles the movement of a unit from one panel to another.
   *
   * @param source The unit that is moving.
   * @param origin The panel from which the unit is moving.
   * @throws NotNearPanel if the target panel is not adjacent to the origin panel.
   */
  override def receiveMove(source: Units, origin: Panels): Unit = {
    /* At this point, we know that the source is in the origin panel
    * Otherwise, the program would stop on the second call of the double dispatch */
    if (this.near(origin)) {
      origin.removeUnit(source)
      this.addUnitToPanel(source)
    } else throw new NotNearPanel("The target panel is not near the origin panel")
  }

  /**
   * Handles the effect of a meteorite attack on the panel.
   *
   * @param source The magic character casting the meteorite.
   */
  override def receiveMeteorite(source: IMagicCharacter): Unit = {
    for (unit <- this.units) {
      unit.setHp(unit.getUnitHp - source.getCurrentMD)
    }
    if (source.getUsedPowerUp) {
      source.resetMD()
    }
    source.setMana(source.getCharacterMana - 50)
  }

  /**
   * Throws an exception indicating that the panel is not a valid target for the action.
   *
   * @throws NotTargetForThisAction always.
   */
  override def DD_exceptionsTarget(): Unit = {
    throw new NotTargetForThisAction("A Panel is not a target of this action")
  }

  /**
   * Throws an exception indicating that the panel cannot consume a potion by a magic character.
   *
   * @param source The magic character attempting to consume a potion.
   */
  override def ConsumePotionMagicCharacter(source: IMagicCharacter): Unit = DD_exceptionsTarget()

  /**
   * Throws an exception indicating that the panel cannot consume a potion by a unit.
   *
   * @param source The unit attempting to consume a potion.
   */
  override def ConsumePotionUnits(source: Units): Unit = DD_exceptionsTarget()

  /**
   * Throws an exception indicating that the panel cannot receive purification.
   *
   * @param source The magic character attempting to purify the panel.
   */
  override def receivePurification(source: IMagicCharacter): Unit = DD_exceptionsTarget()

  /**
   * Throws an exception indicating that the panel cannot have a weapon set by a black magician.
   *
   * @param source The black magician attempting to set a weapon.
   */
  override def SetWeaponByBlackMagician(source: BlackMagician): Unit = DD_exceptionsTarget()

  /**
   * Throws an exception indicating that the panel cannot receive recovery.
   *
   * @param source The magic character attempting to recover the panel.
   */
  override def receiveRecovery(source: IMagicCharacter): Unit = DD_exceptionsTarget()

  /**
   * Throws an exception indicating that the panel cannot receive a thunder attack.
   *
   * @param source The magic character casting thunder.
   */
  override def receiveThunder(source: IMagicCharacter): Unit = DD_exceptionsTarget()

  /**
   * Throws an exception indicating that the panel cannot have a weapon set by an archer.
   *
   * @param source The archer attempting to set a weapon.
   */
  override def SetWeaponByArcher(source: Archer): Unit = DD_exceptionsTarget()

  /**
   * Throws an exception indicating that the panel cannot have a weapon set by a knight.
   *
   * @param source The knight attempting to set a weapon.
   */
  override def SetWeaponByKnight(source: Knight): Unit = DD_exceptionsTarget()

  /**
   * Throws an exception indicating that the panel cannot have a weapon set by a thief.
   *
   * @param source The thief attempting to set a weapon.
   */
  override def SetWeaponByThief(source: Thief): Unit = DD_exceptionsTarget()

  /**
   * Throws an exception indicating that the panel cannot have a weapon set by a white wizard.
   *
   * @param source The white wizard attempting to set a weapon.
   */
  override def SetWeaponByWhiteWizard(source: WhiteWizard): Unit = DD_exceptionsTarget()

  /**
   * Throws an exception indicating that the panel cannot receive an attack.
   *
   * @param source The unit attempting to attack the panel.
   */
  override def receiveAttack(source: Units): Unit = DD_exceptionsTarget()
}

