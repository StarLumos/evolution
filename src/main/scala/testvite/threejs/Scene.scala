package threejs

import scala.scalajs.js
import scala.scalajs.js.annotation.*
import threejs.Object3D

@js.native
@JSImport("three", "Scene")
class Scene() extends js.Object:
    def add(obj: Object3D): Unit = js.native
