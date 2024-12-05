package model.exceptions

/**
 * This exception is thrown when a factory is created with an invalid type.
 * @param s the message to be displayed
 */
class InvalidFactoryType(val s: String) extends IllegalArgumentException(s) {
    
}
