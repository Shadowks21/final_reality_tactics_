package model.exceptions

/**
 * Exception thrown when the source is not valid for the action.
 *
 * @param message The detail message explaining the reason for the exception.
 */
class NotSourceForThisAction(message: String) extends Exception(message) {

}
