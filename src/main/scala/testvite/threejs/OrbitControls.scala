package threejs

import scala.scalajs.js
import scala.scalajs.js.annotation.*
import org.scalajs.dom
import threejs.PerspectiveCamera

@js.native
@JSImport("three/examples/jsm/controls/OrbitControls.js", "OrbitControls")
class OrbitControls(camera: PerspectiveCamera, domElement: dom.HTMLElement) extends js.Object:
    var enableDamping: Boolean = js.native
    var dampingFactor: Double = js.native
    var maxPolarAngle: Double = js.native
    def update(): Unit = js.native
