package model.units

import api.{GameObject, IGameController, Source, Target}
import model.actions.IAction

trait Units extends GameObject with Source with Target{
  protected val name: String
  protected var hp: Int
  protected val defense: Int
  protected val weight: Int
  protected val unit_id: Int
  protected var actionBar: Double
  
  def getUnitName: String

  def getUnitHp: Int

  def getUnitDefense: Int

  def getUnitWeight: Int
  
  def getActionBar: Double

  def getMaxActionBar: Double
  
  def setActionBar(n: Double): Unit
}
