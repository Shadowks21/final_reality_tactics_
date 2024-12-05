package model.factory

import api.GameObject

/**
 * Factory for creating GameObjects
 * @tparam T Type of GameObject to create
 */
trait GameObjectFactory[+T <: GameObject] {

  /**
   * Create a new GameObject
   * @return New GameObject
   */
  def create(): T

}
