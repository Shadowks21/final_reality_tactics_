package model.factory

/**
 * Counter for generating unique IDs for GameObjects
 */
object CounterId {
  
  /**
   * Counter for generating unique IDs
   */
  private var counter: Int = 13

  /**
   * Get the next unique ID
   * @return Next unique ID
   */
  def nextCounterId: Int = {
      counter += 1
      counter
  }
}
