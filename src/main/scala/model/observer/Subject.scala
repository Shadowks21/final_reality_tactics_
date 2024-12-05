package model.observer

/**
 * A trait that defines the Subject of the Observer pattern.
 * @tparam T The type of the response that the subject will notify to the observers.
 */
trait Subject[T] {
  /**
   * Attaches an observer to the subject.
   * @param observer The observer to attach.
   */
  def attach(observer: Observer[T]): Unit
  
  /**
   * Notifies all the observers of the subject.
   * @param response The response to notify to the observers.
   */
  def notifyObservers(response: T): Unit
}
