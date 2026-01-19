package threejs

import scala.scalajs.js
import scala.scalajs.js.annotation.*
import threejs.BoxGeometry
import threejs.Object3D

@js.native
@JSImport("three", "Mesh")
class Mesh(geometry: BoxGeometry, material: MeshNormalMaterial) extends Object3D
