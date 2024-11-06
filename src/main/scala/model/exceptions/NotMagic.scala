package model.exceptions

/**
 * Exception thrown when a weapon or character isn't magic.
 *
 * @param message The detail message explaining the reason for the exception.
 */
class NotMagic(message: String) extends Exception(message) {

}
