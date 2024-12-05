package model.factory.usable

import model.factory.AbstractGOFactory
import model.usable.Usable

/**
 * Factory for creating Usable GameObjects.
 * @tparam T Type of GameObject to create
 */
abstract class AbstractUsableFactory[+T <: Usable] extends AbstractGOFactory[T] with UsableFactory[T] {
  
}
