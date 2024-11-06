package model.units

import api.{GameObject, Source, Target}
import model.actions.IAction
import model.panel.Panels

/**
 * Trait representing a unit in the game.
 * A unit is a game object that can act as both a source and a target of actions.
 */
trait Units extends GameObject with Source with Target {
  /**
   * The current health points of the unit.
   */
  protected var hp: Int

  /**
   * The defense value of the unit.
   */
  protected var defense: Int

  /**
   * The weight of the unit.
   */
  protected val weight: Int

  /**
   * The unique identifier of the unit.
   */
  protected val unit_id: Int

  /**
   * The current value of the unit's action bar.
   */
  protected var actionBar: Double

  /**
   * The maximum health points of the unit.
   */
  protected val maxHp: Int

  /**
   * Indicates whether the unit is alive.
   */
  protected var isAlive: Boolean

  /**
   * The panel on which the unit is currently located.
   */
  protected var panel: Option[Panels]

  /**
   * Gets the name of the unit.
   *
   * @return The name of the unit.
   */
  def getUnitName: String

  /**
   * Gets the current health points of the unit.
   *
   * @return The current health points of the unit.
   */
  def getUnitHp: Int

  /**
   * Gets the defense value of the unit.
   *
   * @return The defense value of the unit.
   */
  def getUnitDefense: Int

  /**
   * Gets the weight of the unit.
   *
   * @return The weight of the unit.
   */
  def getUnitWeight: Int

  /**
   * Gets the current value of the unit's action bar.
   *
   * @return The current value of the unit's action bar.
   */
  def getActionBar: Double

  /**
   * Gets the maximum value of the unit's action bar.
   *
   * @return The maximum value of the unit's action bar.
   */
  def getMaxActionBar: Double

  /**
   * Gets the maximum health points of the unit.
   *
   * @return The maximum health points of the unit.
   */
  def getMaxHp: Int

  /**
   * Gets the attack value of the unit.
   *
   * @return The attack value of the unit.
   */
  def getAttack: Int

  /**
   * Gets whether the unit is alive.
   *
   * @return True if the unit is alive, false otherwise.
   */
  def getAlive: Boolean

  /**
   * Gets the panel on which the unit is currently located.
   *
   * @return An option containing the panel if the unit is on a panel, None otherwise.
   */
  def getPanel: Option[Panels]

  /**
   * Gets the actions available to the unit.
   *
   * @return A vector of actions available to the unit.
   */
  def getActions: Vector[IAction]

  /**
   * Sets the health points of the unit.
   *
   * @param h The new health points of the unit.
   */
  def setHp(h: Int): Unit

  /**
   * Sets the value of the unit's action bar.
   *
   * @param n The new value of the unit's action bar.
   */
  def setActionBar(n: Double): Unit

  /**
   * Sets the defense value of the unit.
   *
   * @param m The new defense value of the unit.
   */
  def setDefense(m: Int): Unit

  /**
   * Sets the panel on which the unit is located.
   *
   * @param p An option containing the new panel for the unit.
   */
  def setPanel(p: Option[Panels]): Unit

  /**
   * Sets the actions available to the unit.
   *
   * @param a A vector of new actions available to the unit.
   */
  def setActions(a: Vector[IAction]): Unit
}
