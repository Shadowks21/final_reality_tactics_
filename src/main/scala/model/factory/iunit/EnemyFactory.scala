package model.factory.iunit

import model.units.Enemy

/**
 * EnemyFactory is a factory for creating Enemy objects. Values are set to the default values to simplify to initialize.
 * @param name Name of the Enemy
 * @param hp Hit points of the Enemy
 * @param defense Defense of the Enemy
 * @param weight Weight of the Enemy
 * @param attack Attack of the Enemy
 */
class EnemyFactory(var name: String = "Mag Roader", var hp: Int = 1000, var defense: Int = 300, var weight: Int = 400, var attack: Int = 470) extends AbstractIUnitFactory[Enemy] {

  /**
   * Initializes the values of the Enemy based on the name given.
   * @param name Name of the Enemy
   * @return A tuple with the values of the Enemy
   */
  private def initialize(name: String): (String, Int, Int, Int, Int) = {
    name match {
      case "Crawly" => ("Crawly", 800, 400, 350, 340)
      case "Nohrabbit" => ("Nohrabbit", 200, 100, 40, 60)
      case "Primordite" => ("Primordite", 900, 250, 400, 320)
      case "Scorpion" => ("Scorpion", 1200, 500, 500, 500)
      case "Mag Roader" => ("Mag Roader", 1000, 300, 400, 470)
    }
  }
  
  /**
   * Creates a new Enemy based on the name given.
   * @return A new Enemy with default values.
   */
  def this(name: String) = {
    this()
    val (n, h, d, w, a) = initialize(name)
    this.name = n
    this.hp = h
    this.defense = d
    this.weight = w
    this.attack = a
  }
  
  /**
   * Creates a new Enemy with the values of the factory.
   * @return A new Enemy with the values of the factory
   */
  override def create(): Enemy = {
    new Enemy(name, hp, defense, weight, attack, counterId.nextCounterId)
  }
}
