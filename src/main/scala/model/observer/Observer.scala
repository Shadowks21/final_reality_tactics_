package model.observer

/**
 * A trait that defines the Observer of the Observer pattern.
 * @tparam T The type of the response that the observer will receive.
 */
trait Observer[T] {
  /**
   * Updates the observer with the response of the subject.
   * @param subject The subject that notified the response.
   * @param response The response of the subject.
   */
  def update(subject: Subject[T], response: T): Unit
}
