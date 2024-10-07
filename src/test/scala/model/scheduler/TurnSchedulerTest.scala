package model.scheduler

import model.units.characters.ICharacter
import model.units.characters.magic.BlackMagician
import model.units.characters.normal.Knight
import model.units.{Enemies, Units}
import model.usable.weapons.Weapon
import model.usable.weapons.normal.Sword
import munit.FunSuite

class TurnSchedulerTest extends FunSuite {

  var P1: TurnScheduler = _
  var unit1: Units = _
  var unit2: ICharacter = _
  var unit3: ICharacter = _
  var number: Int = 1

  override def beforeEach(context: BeforeEach): Unit = {
    P1 = new TurnScheduler()
    unit1 = new Enemies("Hi", 100, 200, 300, 400, 5)
    unit2 = new Knight("Son Goanda", 100, 200, 300, 6)
    unit3 = new BlackMagician("Cronos", 100, 200, 300, 7, 400)
  }

  test("The Scheduler must be able to add and remove units from the Turn Scheduler") {
    assertEquals(P1.getSchedulerUnits.size, 0)
    P1.addUnitToScheduler(unit1)
    P1.addUnitToScheduler(unit2)
    assertEquals(P1.getSchedulerUnits.size, 2)
    P1.removeUnitFromScheduler(unit2)
    assertEquals(P1.getSchedulerUnits.size, 1)
    P1.removeUnitFromScheduler(unit1)
    val Compare: Vector[Units] = Vector.empty
    assertEquals(P1.getSchedulerUnits, Compare)
  }
  
  test("The Scheduler must be able to calculate the maximum of the action bar for all units") {
    P1.addUnitToScheduler(unit1)
    P1.addUnitToScheduler(unit2)
    P1.addUnitToScheduler(unit3)
    unit2.setWeapon(new Sword("Espada Z", 100, 200, unit2, 5))
    val Compare1: Vector[Double] = P1.getMaxActionBarUnits
    val Compare2: Vector[Double] = P1.getSchedulerUnits.map(_.getMaxActionBar)
    assertEquals(Compare1, Compare2)
  }
  
  test("The Scheduler must keep record of the action bar from the units in battle") {
    val Compare: Vector[Double] = Vector(unit1.getActionBar, unit2.getActionBar)
    P1.addUnitToScheduler(unit1)
    P1.addUnitToScheduler(unit2)
    assertEquals(P1.record, Compare)
  }
  
  test("The Scheduler must be able to reset the action bar from a unit") {
    unit1.setActionBar(unit1.getMaxActionBar)
    assert(unit1.getActionBar != 0.0)
    P1.addUnitToScheduler(unit1)
    P1.resetActionBar(unit1)
    assertEquals(unit1.getActionBar, 0.0)
  }
  
  test("The Scheduler must be able to simultaneously increase the action bar of all units in battle by an arbitrary amount") {
    var actionBars: Vector[Double] = Vector(unit1.getActionBar, unit2.getActionBar)
    actionBars = actionBars.map(u => u + number)
    P1.addUnitToScheduler(unit1)
    P1.addUnitToScheduler(unit2)
    P1.increaseActionBarForAll(number)
    assertEquals(P1.record, actionBars)
  }
  
  test("The Scheduler should be able to point out if a unit completed its action bar") {
    P1.addUnitToScheduler(unit1)
    P1.addUnitToScheduler(unit2)
    var Compare2: Vector[Boolean] = Vector.empty
    for(o <- P1.getSchedulerUnits) {
      if (o.getActionBar < o.getMaxActionBar) {
        Compare2 = Compare2.appended(false)
      } else Compare2 = Compare2.appended(true)
    }
    assertEquals(P1.completeOrNot, Compare2)
  }
  
  test("The Scheduler must be able to deliver all the units that completed their action bar in order") {
    P1.addUnitToScheduler(unit1)
    P1.addUnitToScheduler(unit2)
    P1.increaseActionBarForAll(1000) // simultaneously increments by a value that is bigger than the\
    assertEquals((unit1.getActionBar,unit2.getActionBar), (1000.0,1000.0))
    // biggest value of the character's actions bar in combat
    var Compare1: Vector[Units] = Vector.empty
    for (o <- P1.getSchedulerUnits) {
      if (o.getActionBar - o.getMaxActionBar > 0) Compare1 = Compare1.appended(o)
    }
    val Compare3: Vector[Units] = Compare1.sortWith((c1, c2) => (c1.getActionBar - c1.getMaxActionBar) > (c2.getActionBar - c2.getMaxActionBar))
    assertEquals(P1.deliverCompleteAB, Compare3)
    assertEquals(P1.deliverCompleteAB, Vector(unit2, unit1))
  }
  
  test("The Scheduler must point to a single unit that is in turn") {
    P1.addUnitToScheduler(unit1)
    P1.addUnitToScheduler(unit2)
    P1.increaseActionBarForAll(1000)
    assertEquals(P1.unitInTurn, Some(unit2))
  }
}
