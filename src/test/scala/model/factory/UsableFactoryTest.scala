package model.factory

import model.factory.usable.potion.{HealingFactory, MagicForceFactory, ManaFactory, StrengthFactory}
import model.factory.usable.weapon.{BowFactory, DaggerFactory, StaffFactory, SwordFactory, WandFactory}
import model.units.Enemy
import model.units.characters.magic.{BlackMage, WhiteMage}
import model.units.characters.normal.{Archer, Knight, Thief}
import model.usable.weapons.common.{Bow, Dagger, Sword}
import model.usable.weapons.magic.{Staff, Wand}
import model.usable.potions.{Healing, MagicForce, Mana, Strength}
import munit.FunSuite

class UsableFactoryTest extends FunSuite {

  var _swordFactory: SwordFactory = _
  var _bowFactory: BowFactory = _
  var _daggerFactory: DaggerFactory = _
  var _wandFactory: WandFactory = _
  var _staffFactory: StaffFactory = _
  var _healingFactory: HealingFactory = _
  var _magicForceFactory: MagicForceFactory = _
  var _manaFactory: ManaFactory = _
  var _strengthFactory: StrengthFactory = _
  var _Knight: Knight = _
  var _Archer: Archer = _
  var _Thief: Thief = _
  var _BlackMage: BlackMage = _
  var _WhiteMage: WhiteMage = _
  var _Enemy: Enemy = _


  override def beforeEach(context: BeforeEach): Unit = {
    _swordFactory = new SwordFactory
    _bowFactory = new BowFactory
    _daggerFactory = new DaggerFactory
    _wandFactory = new WandFactory
    _staffFactory = new StaffFactory
    _healingFactory = new HealingFactory
    _magicForceFactory = new MagicForceFactory
    _manaFactory = new ManaFactory
    _strengthFactory = new StrengthFactory
    _Knight = new Knight("Arthur", 100, 10, 10, 50)
    _Archer = new Archer("Robin", 100, 10, 10, 51)
    _Thief = new Thief("Rob", 100, 10, 10, 52)
    _WhiteMage = new WhiteMage("Merlin", 100, 10, 10, 10, 53)
    _BlackMage = new BlackMage("Morgana", 100, 10, 10, 10, 54)
    _Enemy = new Enemy("Enemy", 100, 10, 10, 10, 55)
  }
  
  test("Sword Factory only can be used by compatible units") {
    val sword1 = _Knight.createUsable[Sword](_swordFactory)
    assertEquals(sword1.getUsableName, "Excalibur")
    assert(sword1.isInstanceOf[Sword])
    val sword2 = _Thief.createUsable[Sword](_swordFactory)
    assertEquals(sword2.getUsableName, "Excalibur")
    assert(sword2.isInstanceOf[Sword])
    val sword3 = _Archer.createUsable[Sword](_swordFactory)
    assertEquals(sword3.getUsableName, "Excalibur")
    assert(sword3.isInstanceOf[Sword])
    interceptMessage[IllegalArgumentException]("This character cannot use this factory. The usable type is incompatible.") {
      val sword4 = _BlackMage.createUsable[Sword](_swordFactory)
    }
    interceptMessage[IllegalArgumentException]("This character cannot use this factory. The usable type is incompatible.") {
      val sword5 = _WhiteMage.createUsable[Sword](_swordFactory)
    }
  }
  
  test("Bow Factory only can be used by compatible units") {
    val bow1 = _Knight.createUsable[Bow](_bowFactory)
    assertEquals(bow1.getUsableName, "Dark Bow")
    assertEquals(bow1.getClass, classOf[Bow])
    val bow2 = _Archer.createUsable[Bow](_bowFactory)
    assertEquals(bow2.getUsableName, "Dark Bow")
    assertEquals(bow2.getClass, classOf[Bow])
    val bow3 = _WhiteMage.createUsable[Bow](_bowFactory)
    assertEquals(bow3.getUsableName, "Dark Bow")
    assertEquals(bow3.getClass, classOf[Bow])
    interceptMessage[IllegalArgumentException]("This character cannot use this factory. The usable type is incompatible.") {
      val bow4 = _BlackMage.createUsable[Bow](_bowFactory)
    }
    interceptMessage[IllegalArgumentException]("This character cannot use this factory. The usable type is incompatible.") {
      val bow5 = _Thief.createUsable[Bow](_bowFactory)
    }
  }
  
  test("Dagger Factory only can be used by compatible units") {
    val dagger1 = _Knight.createUsable[Dagger](_daggerFactory)
    assertEquals(dagger1.getUsableName, "Daggers")
    assertEquals(dagger1.getClass, classOf[Dagger])
    val dagger2 = _Thief.createUsable[Dagger](_daggerFactory)
    assertEquals(dagger2.getUsableName, "Daggers")
    assertEquals(dagger2.getClass, classOf[Dagger])
    val dagger3 = _BlackMage.createUsable[Dagger](_daggerFactory)
    assertEquals(dagger3.getUsableName, "Daggers")
    assertEquals(dagger3.getClass, classOf[Dagger])
    interceptMessage[IllegalArgumentException]("This character cannot use this factory. The usable type is incompatible.") {
      val dagger4 = _WhiteMage.createUsable[Dagger](_daggerFactory)
    }
    interceptMessage[IllegalArgumentException]("This character cannot use this factory. The usable type is incompatible.") {
      val dagger5 = _Archer.createUsable[Dagger](_daggerFactory)
    }
  }
  
  test("Wand Factory only can be used by compatible units") {
    val wand1 = _WhiteMage.createUsable[Wand](_wandFactory)
    assertEquals(wand1.getUsableName, "Wonder Wand")
    assertEquals(wand1.getClass, classOf[Wand])
    val wand2 = _BlackMage.createUsable[Wand](_wandFactory)
    assertEquals(wand2.getUsableName, "Wonder Wand")
    assertEquals(wand2.getClass, classOf[Wand])
    val wand3 = _Archer.createUsable[Wand](_wandFactory)
    assertEquals(wand3.getUsableName, "Wonder Wand")
    assertEquals(wand3.getClass, classOf[Wand])
    interceptMessage[IllegalArgumentException]("This character cannot use this factory. The usable type is incompatible.") {
      val wand4 = _Knight.createUsable[Wand](_wandFactory)
    }
    interceptMessage[IllegalArgumentException]("This character cannot use this factory. The usable type is incompatible.") {
      val wand5 = _Thief.createUsable[Wand](_wandFactory)
    }
  }
  
  test("Staff Factory only can be used by compatible units") {
    val staff1 = _WhiteMage.createUsable[Staff](_staffFactory)
    assertEquals(staff1.getUsableName, "Staves")
    assertEquals(staff1.getClass, classOf[Staff])
    val staff2 = _BlackMage.createUsable[Staff](_staffFactory)
    assertEquals(staff2.getUsableName, "Staves")
    assertEquals(staff2.getClass, classOf[Staff])
    interceptMessage[IllegalArgumentException]("This character cannot use this factory. The usable type is incompatible.") {
      val staff3 = _Archer.createUsable[Staff](_staffFactory)
    }
    interceptMessage[IllegalArgumentException]("This character cannot use this factory. The usable type is incompatible.") {
      val staff4 = _Knight.createUsable[Staff](_staffFactory)
    }
    interceptMessage[IllegalArgumentException]("This character cannot use this factory. The usable type is incompatible.") {
      val staff5 = _Thief.createUsable[Staff](_staffFactory)
    }
  }
  
  test("Healing Factory can be used by all characters") {
    val healing1 = _Knight.createUsable[Healing](_healingFactory)
    assertEquals(healing1.getUsableName, "Heal Potion")
    assertEquals(healing1.getClass, classOf[Healing])
    val healing2 = _WhiteMage.createUsable[Healing](_healingFactory)
    assertEquals(healing2.getUsableName, "Heal Potion")
    assertEquals(healing2.getClass, classOf[Healing])
    val healing3 = _BlackMage.createUsable[Healing](_healingFactory)
    assertEquals(healing3.getUsableName, "Heal Potion")
    assertEquals(healing3.getClass, classOf[Healing])
    val healing4 = _Thief.createUsable[Healing](_healingFactory)
    assertEquals(healing4.getUsableName, "Heal Potion")
    assertEquals(healing4.getClass, classOf[Healing])
    val healing5 = _Archer.createUsable[Healing](_healingFactory)
    assertEquals(healing5.getUsableName, "Heal Potion")
  }
  
  test("Magic Force Factory only can be used by magic characters") {
    val magicForce1 = _WhiteMage.createUsable[MagicForce](_magicForceFactory)
    assertEquals(magicForce1.getUsableName, "Magic Force Potion")
    assertEquals(magicForce1.getClass, classOf[MagicForce])
    val magicForce2 = _BlackMage.createUsable[MagicForce](_magicForceFactory)
    assertEquals(magicForce2.getUsableName, "Magic Force Potion")
    assertEquals(magicForce2.getClass, classOf[MagicForce])
    interceptMessage[IllegalArgumentException]("This character cannot use this factory. The usable type is incompatible.") {
      val magicForce3 = _Knight.createUsable[MagicForce](_magicForceFactory)
    }
    interceptMessage[IllegalArgumentException]("This character cannot use this factory. The usable type is incompatible.") {
      val magicForce4 = _Thief.createUsable[MagicForce](_magicForceFactory)
    }
    interceptMessage[IllegalArgumentException]("This character cannot use this factory. The usable type is incompatible.") {
      val magicForce5 = _Archer.createUsable[MagicForce](_magicForceFactory)
    }
  }
  
  test("Mana Factory only can be used by magic characters") {
    val mana = _WhiteMage.createUsable[Mana](_manaFactory)
    assertEquals(mana.getUsableName, "Mana Potion")
    assertEquals(mana.getClass, classOf[Mana])
    val mana2 = _BlackMage.createUsable[Mana](_manaFactory)
    assertEquals(mana2.getUsableName, "Mana Potion")
    assertEquals(mana2.getClass, classOf[Mana])
    interceptMessage[IllegalArgumentException]("This character cannot use this factory. The usable type is incompatible.") {
      val mana3 = _Knight.createUsable[Mana](_manaFactory)
    }
    interceptMessage[IllegalArgumentException]("This character cannot use this factory. The usable type is incompatible.") {
      val mana4 = _Thief.createUsable[Mana](_manaFactory)
    }
    interceptMessage[IllegalArgumentException]("This character cannot use this factory. The usable type is incompatible.") {
      val mana5 = _Archer.createUsable[Mana](_manaFactory)
    }
  }
  
  test("Strength Factory can be used by all characters") {
    val strength1 = _Knight.createUsable[Strength](_strengthFactory)
    assertEquals(strength1.getUsableName, "Strength Potion")
    assertEquals(strength1.getClass, classOf[Strength])
    val strength2 = _WhiteMage.createUsable[Strength](_strengthFactory)
    assertEquals(strength2.getUsableName, "Strength Potion")
    assertEquals(strength2.getClass, classOf[Strength])
    val strength3 = _BlackMage.createUsable[Strength](_strengthFactory)
    assertEquals(strength3.getUsableName, "Strength Potion")
    assertEquals(strength3.getClass, classOf[Strength])
    val strength4 = _Thief.createUsable[Strength](_strengthFactory)
    assertEquals(strength4.getUsableName, "Strength Potion")
    assertEquals(strength4.getClass, classOf[Strength])
    val strength5 = _Archer.createUsable[Strength](_strengthFactory)
    assertEquals(strength5.getUsableName, "Strength Potion")
    assertEquals(strength5.getClass, classOf[Strength])
  }
}
