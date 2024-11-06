# Tarea 2 - Entrega Final 2 - Final Reality Tactics

#### By Marcelo Zamorano

This project aims to simulate the API of the video game Final Fantasy I.
In this part, the foundations for interactions between game characters will be established,
creating the base hierarchy of traits and classes for the proper functioning of the entire project.

## GameController

This delivery consists of creating the necessary methods for the game controller to perform all class interactions, such as attacking, equipping a weapon, etc.

------------------------------

## Overview

This project implements a basic framework for a turn-based RPG combat system, similar to those found in classic games like Final Fantasy. The system is built around a **Turn Scheduler** that dynamically assigns turns to units based on their weight and weapon attributes (action bar). Although the current implementation does not simulate the full combat flow, it lays the foundation by providing all the necessary components and mechanics that can be easily connected later to create a complete game.

The system is divided into several packages, each responsible for different aspects of the game:

- **Units** (`model.units`): Defines all the units or characters in the game.
- **Actions** (`model.actions`): Defines the actions that units can perform.
- **Usables** (`model.usables`): Contains items like weapons and potions.
- **Players** (`model.players`): Manages the players who control the units.
- **Panels** (`model.panels`): Represents the 2D map of the game.
- **Turn Scheduler** (`model.TurnScheduler`): Manages the flow of turns during combat.

## Traits as Generalized Types

The project extensively uses **traits** to define generalized types, allowing for flexible and modular development of concrete classes. This is particularly relevant in the implementation of **units** and **weapons**.

### Units

All units in the game are built on traits that define a generalized structure for characters and enemies. For example, `ICharacter` is a trait that represents the most general form of a character, ensuring that each unit shares basic attributes like `name`, `hp`, `defense`, and `weight`. Specific types of units, such as `BlackMagician` or `WhiteWizard`, extend more specialized traits like `MagicCharacter` to add unique properties, such as `mana`.

This hierarchy ensures that all units in the game adhere to a common interface while allowing customization through concrete classes.

### Weapons

Weapons follow a similar pattern, with the trait `Usable` serving as the base for all usable items in the game, including weapons. The trait `Weapon` refines this, specifying attributes like `attack` and `weight`, while more specific classes like `Sword` or `Staff` implement these attributes concretely. Additionally, magical weapons like `Staff` or `Wand` extend from `MagicWeapon`, adding properties like `magic_attack`.

This trait-based system allows for consistent handling of different weapons while maintaining the flexibility to add new types of weapons in the future.

## Key Classes and Components

### 1. **Units**

Each unit in the game inherits from a base trait and adds its own specific characteristics. For example:

- `BlackMagician` and `WhiteWizard` are specialized magical units that inherit common behavior from the `MagicCharacter` trait.
- These units are controlled by the player and have attributes like health (`hp`), defense, and mana, which dictate their role in the game.

### 2. **Usables**

The trait `Usable` defines items that can be used in combat, including weapons and potions:

- Weapons like `Sword`, `Dagger`, and `Bow` are concrete implementations of the `Weapon` trait. They have attributes like attack power and weight.
- Magical weapons like `Staff` and `Wand` extend from the `MagicWeapon` class, adding properties like magic attack.

### 3. **Actions**

Actions in the game are modeled using traits and classes that represent both actions with usable items (like `SetWeapon` or `ConsumePotion`) and actions without items (like `Move` or `Attack`).

### 4. **Players**

Players are responsible for managing their units. The `Players` class allows handling multiple characters, converting their attributes to JSON for serialization.

### 5. **Panels**

Panels represent a 2D map of the game world. Each panel contains a list of units currently occupying that space, allowing interaction between units on the map.

### 6. **Turn Scheduler**

The `TurnScheduler` class is responsible for managing the action bars of units and determining the order of turns. It can:

- Add and remove units from the scheduler.
- Calculate the maximum action bar for each unit.
- Increment the action bars of all units simultaneously.
- Track which units have completed their action bars and are ready to take their turn.

## Double Dispatch

The project uses the **Double Dispatch** design pattern to handle interactions between different types sources, actions and targets. In this proyect
we set units as unique sources, and targets as units, usables and panels.
The double dispatch is used in two different situations, first, we desambiguate the source and the action that the source is going to perform, then, with the type information of source and action, we can desambiguate the target. This pattern allows an operation to invoke a method on two different objects, enabling each object to handle the operation appropriately based on its type.

For example, when a unit receives an attack, the `receiveAttack` method is called on the target unit, passing the attacking unit as a parameter. This allows the target unit to determine how to handle the attack based on its own type and the type of the attacking unit.
Some custom exceptions are
- NotSourceForThisAction: Used when the source unit is not valid for the action.
- NotTargetForThisAction: Used when the target unit is not valid for the action.
- NotWeaponEquipped: Used when the source character does not have a weapon equipped.
- NotEnoughMana: Used when the source magic character does not have enough mana to perform a magic action.
- PositiveHP: Used when the source or the target unit has not positive health points.
- NotNearPanel: Used when the target panel is not near the panel origin of the source unit.
- NotMagic: Used when the source unit is not a magic character or a weapon is not magic.
### Double Dispatch Example

```scala
override def receiveAttack(source: Units): Unit = {
  positiveHP()
  setHp(this.getUnitHp - (source.getAttack - source.getUnitDefense))
}
```

In this example, the target unit (this) handles the attack received from the source unit, adjusting its health points (hp) accordingly.
## Exception Handling
The project also implements robust exception handling to ensure that operations are performed safely and controlled. Custom exceptions are used to handle specific cases, such as attempting to perform an action on a unit that is not valid for that action.
### Exception Handling Example
```scala
override def DD_exceptionsSource(): Unit = {
  throw new NotSourceForThisAction("This unit is not a source for this action")
}

override def DD_exceptionsTarget(): Unit = {
  throw new NotTargetForThisAction("This unit is not a target for this action")
}
```
In these examples, custom exceptions (NotSourceForThisAction and NotTargetForThisAction) are thrown when a unit attempts to perform an action for which it is not valid. This ensures that the game flow remains consistent and that errors are handled appropriately.