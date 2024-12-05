package model.observer

import scala.collection.mutable.ListBuffer

/**
 * An abstract class that implements the Subject of the Observer pattern. Here are implemented the Subject's methods.
 * @tparam T The type of the response that the subject will notify to the observers.
 */
class AbstractSubject[T] extends Subject[T] {
  /**
   * A list of observers that are attached to the subject.
   */
  private val observers: ListBuffer[Observer[T]] = ListBuffer.empty
  
  /**
   * Attaches an observer to the subject.
   * @param observer The observer to attach.
   */
  override def attach(observer: Observer[T]): Unit = {
    observers += observer
  }
  
  /**
   * Notifies all the observers of the subject's state.
   * @param response The response to notify to the observers.
   */
  override def notifyObservers(response: T): Unit = {
    observers.foreach(observer => observer.update(this, response))
  }
}
