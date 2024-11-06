package model.ddtest

/**
 * Test set of the set weapon action
 */
class DDtestSetWeapon extends DDtest {
    test("Knight only can equip sword, dagger, and bow") {
      knight.doAction(setweapon, sword)
      assertEquals(knight.getWeapon.get, sword)
      knight.doAction(setweapon, dagger)
      assertEquals(knight.getWeapon.get, dagger)
      knight.doAction(setweapon, bow)
      assertEquals(knight.getWeapon.get, bow)
    }

    test("Archer only can equip sword, bow and wand") {
      archer.doAction(setweapon, sword)
      assertEquals(archer.getWeapon.get, sword)
      archer.doAction(setweapon, bow)
      assertEquals(archer.getWeapon.get, bow)
      archer.doAction(setweapon, wand)
      assertEquals(archer.getWeapon.get, wand)
    }

    test("Thief only can equip sword and dagger") {
      thief.doAction(setweapon, sword)
      assertEquals(thief.getWeapon.get, sword)
      thief.doAction(setweapon, dagger)
      assertEquals(thief.getWeapon.get, dagger)
    }

    test("Black Magician only can equip dagger, wand and staff") {
      blackmagician.doAction(setweapon, dagger)
      assertEquals(blackmagician.getWeapon.get, dagger)
      blackmagician.doAction(setweapon, wand)
      assertEquals(blackmagician.getWeapon.get, wand)
      blackmagician.doAction(setweapon, staff)
      assertEquals(blackmagician.getWeapon.get, staff)
    }

    test("White Wizard only can equip bow, wand and staff") {
      whitewizard.doAction(setweapon, bow)
      assertEquals(whitewizard.getWeapon.get, bow)
      whitewizard.doAction(setweapon, wand)
      assertEquals(whitewizard.getWeapon.get, wand)
      whitewizard.doAction(setweapon, staff)
      assertEquals(whitewizard.getWeapon.get, staff)
    }
}
