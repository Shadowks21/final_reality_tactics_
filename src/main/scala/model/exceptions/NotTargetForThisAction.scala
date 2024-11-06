package model.exceptions

/**
 * Exception thrown when the target is not valid for the action.
 *
 * @param message The detail message explaining the reason for the exception.
 */
class NotTargetForThisAction(message: String) extends Exception(message) {

}
