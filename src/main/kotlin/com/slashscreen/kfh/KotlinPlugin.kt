package com.slashscreen.kfh

import com.hypixel.hytale.math.matrix.*
import com.hypixel.hytale.math.shape.*
import com.hypixel.hytale.math.vector.*
import com.hypixel.hytale.server.core.plugin.JavaPlugin
import com.hypixel.hytale.server.core.plugin.JavaPluginInit

class KotlinPlugin(init: JavaPluginInit) : JavaPlugin(init)

// Vector2i

fun Vector2i.plus(other: Vector2i): Vector2i = this.add(other)
fun Vector2i.plus(scalar: Int): Vector2i = this.add(Vector2i(scalar, scalar))
fun Vector2i.minus(other: Vector2i): Vector2i = this.subtract(other)
fun Vector2i.minus(scalar: Int): Vector2i = this.subtract(Vector2i(scalar, scalar))
fun Vector2i.times(other: Vector2i): Vector2i = this.scale(other)
fun Vector2i.times(scalar: Int): Vector2i = this.scale(scalar)
fun Vector2i.unaryMinus(): Vector2i = this.negate()
fun Vector2i.unaryPlus(): Vector2i = this

// Vector2l

fun Vector2l.plus(other: Vector2l): Vector2l = this.add(other)
fun Vector2l.plus(scalar: Long): Vector2l = this.add(Vector2l(scalar, scalar))
fun Vector2l.minus(other: Vector2l): Vector2l = this.subtract(other)
fun Vector2l.minus(scalar: Long): Vector2l = this.subtract(Vector2l(scalar, scalar))
fun Vector2l.times(other: Vector2l): Vector2l = this.scale(other)
fun Vector2l.times(scalar: Long): Vector2l = this.scale(scalar)
fun Vector2l.times(scalar: Double): Vector2l = this.scale(scalar)
fun Vector2l.unaryMinus(): Vector2l = this.negate()
fun Vector2l.unaryPlus(): Vector2l = this

// Vector2d

fun Vector2d.plus(other: Vector2d): Vector2d = this.add(other)
fun Vector2d.plus(scalar: Double): Vector2d = this.add((Vector2d(scalar, scalar)))
fun Vector2d.minus(other: Vector2d): Vector2d = this.subtract(other)
fun Vector2d.minus(scalar: Double): Vector2d = this.subtract(Vector2d(scalar, scalar))
fun Vector2d.times(other: Vector2d): Vector2d = this.scale(other)
fun Vector2d.times(scalar: Double): Vector2d = this.scale(scalar)
fun Vector2d.unaryMinus(): Vector2d = this.negate()
fun Vector2d.unaryPlus(): Vector2d = this

// Vector3i

fun Vector3i.plus(other: Vector3i): Vector3i = this.add(other)
fun Vector3i.plus(scalar: Int): Vector3i = this.add(Vector3i(scalar, scalar, scalar))
fun Vector3i.minus(other: Vector3i): Vector3i = this.subtract(other)
fun Vector3i.minus(scalar: Int): Vector3i = this.subtract(Vector3i(scalar, scalar, scalar))
fun Vector3i.times(other: Vector3i): Vector3i = this.scale(other)
fun Vector3i.times(scalar: Int): Vector3i = this.scale(scalar)
fun Vector3i.times(scalar: Double): Vector3i = this.scale(scalar)
fun Vector3i.unaryMinus(): Vector3i = this.negate()
fun Vector3i.unaryPlus(): Vector3i = this

// Vector3l

fun Vector3l.plus(other: Vector3l): Vector3l = this.add(other)
fun Vector3l.plus(scalar: Long): Vector3l = this.add(Vector3l(scalar, scalar, scalar))
fun Vector3l.minus(other: Vector3l): Vector3l = this.subtract(other)
fun Vector3l.minus(scalar: Long): Vector3l = this.subtract(Vector3l(scalar, scalar, scalar))
fun Vector3l.times(other: Vector3l): Vector3l = this.scale(other)
fun Vector3l.times(scalar: Long): Vector3l = this.scale(scalar)
fun Vector3l.times(scalar: Double): Vector3l = this.scale(scalar)
fun Vector3l.unaryMinus(): Vector3l = this.negate()
fun Vector3l.unaryPlus(): Vector3l = this

// Vector3f

fun Vector3f.plus(other: Vector3f): Vector3f = this.add(other)
fun Vector3f.plus(other: Vector3i): Vector3f = this.add(other)
fun Vector3f.plus(scalar: Float): Vector3f = this.add((Vector3f(scalar, scalar, scalar)))
fun Vector3f.minus(other: Vector3f): Vector3f = this.subtract(other)
fun Vector3f.minus(other: Vector3i): Vector3f = this.subtract(other)
fun Vector3f.minus(scalar: Float): Vector3f = this.subtract(Vector3f(scalar, scalar, scalar))
fun Vector3f.times(other: Vector3f): Vector3f = this.scale(other)
fun Vector3f.times(scalar: Float): Vector3f = this.scale(scalar)
fun Vector3f.unaryMinus(): Vector3f = this.negate()
fun Vector3f.unaryPlus(): Vector3f = this

// Vector3d

fun Vector3d.plus(other: Vector3d): Vector3d = this.add(other)
fun Vector3d.plus(other: Vector3i): Vector3d = this.add(other)
fun Vector3d.plus(scalar: Double): Vector3d = this.add((Vector3d(scalar, scalar, scalar)))
fun Vector3d.minus(other: Vector3d): Vector3d = this.subtract(other)
fun Vector3d.minus(other: Vector3i): Vector3d = this.subtract(other)
fun Vector3d.minus(scalar: Double): Vector3d = this.subtract(Vector3d(scalar, scalar, scalar))
fun Vector3d.times(other: Vector3d): Vector3d = this.scale(other)
fun Vector3d.times(scalar: Double): Vector3d = this.scale(scalar)
fun Vector3d.unaryMinus(): Vector3d = this.negate()
fun Vector3d.unaryPlus(): Vector3d = this

// Matrix4d

fun Matrix4d.times(other: Matrix4d): Matrix4d = this.multiply(other)
fun Matrix4d.times(vec: Vector4d): Vector4d = this.multiply(vec)
fun Matrix4d.unaryMinus(): Matrix4d? {
    val c = Matrix4d(this)
    return if (this.invert()) c else null
}
fun Matrix4d.unaryPlus(): Matrix4d = this

// Box

fun Box.plus(pos: Vector3d): Box = this.offset(pos)
fun Box.plus(x: Double, y: Double, z: Double): Box = this.offset(x, y, z)
fun Box.times(scalar: Float): Box = this.scale(scalar)

// Box2d

fun Box2D.plus(vec: Vector2d): Box2D = this.offset(vec)

// Quad4d

fun Quad4d.times(mat: Matrix4d): Quad4d = this.multiply(mat)

// Triangle4d

fun Triangle4d.times(mat: Matrix4d): Triangle4d = this.multiply(mat)
