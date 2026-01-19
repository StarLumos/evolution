package threejs

import scala.scalajs.js
import scala.scalajs.js.annotation.*
import org.scalajs.dom
import threejs.PerspectiveCamera
import threejs.Scene

@js.native
@JSImport("three", "WebGLRenderer")
class WebGLRenderer() extends js.Object:
    def setSize(width: Int, height: Int): Unit = js.native
    val domElement: dom.HTMLElement = js.native
    def render(scene: Scene, camera: PerspectiveCamera): Unit = js.native
