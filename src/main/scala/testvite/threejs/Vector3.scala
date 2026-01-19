package threejs

import scala.scalajs.js
import scala.scalajs.js.annotation.*

@js.native
@JSImport("three", "Vector3")
class Vector3 extends js.Object:
    var x: Double = js.native
    var y: Double = js.native
    var z: Double = js.native
    def normalize(): Vector3 = js.native
    def applyQuaternion(quaternion: js.Dynamic): Vector3 = js.native
    def addScaledVector(v: Vector3, scalar: Double): Vector3 = js.native
    def lengthSq(): Double = js.native
