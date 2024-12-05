package model.factory

import api.GameObject

/**
 * Factory for creating GameObjects
 * @tparam T Type of GameObject to create
 */
abstract class AbstractGOFactory[+T <: GameObject] extends GameObjectFactory[T] {
  
  /**
   * Counter for generating unique IDs
   */
  protected var counterId: CounterId.type = CounterId

}
