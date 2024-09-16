package model.units

import api.GameObject

trait Units (val name: String,
             val hp: Int,
             val defense: Int,
             val weight: Int) extends GameObject{
}
