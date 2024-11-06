package model.exceptions

/**
 * Exception thrown when a unit's HP must be positive to perform or receive an action.
 */
class PositiveHp extends Exception("A unit hp must be positive to do or receive an action") {

}
