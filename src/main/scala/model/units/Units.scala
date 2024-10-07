package model.units

import api.GameObject

trait Units extends GameObject{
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
