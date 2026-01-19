package threejs

import scala.scalajs.js
import scala.scalajs.js.annotation.*
import threejs.Vector3

@js.native
@JSImport("three", "PerspectiveCamera")
class PerspectiveCamera(fov: Double, aspect: Double, near: Double, far: Double) extends js.Object:
    val position: Vector3 = js.native
    def updateProjectionMatrix(): Unit = js.native
