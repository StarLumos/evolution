package testvite

import scala.scalajs.js
import org.scalajs.dom
import threejs.*

object Main:
    def main(args: Array[String]): Unit =
        val container = dom.document.querySelector("#app")
        if container == null then
            dom.console.error("#app element not found")
            return

        container.innerHTML = ""

        val scene = new Scene()

        var width = dom.window.innerWidth.toInt
        var height = dom.window.innerHeight.toInt

        val camera = new PerspectiveCamera(
            75,
            width.toDouble / height.toDouble,
            0.1,
            1000
        )

        val renderer = new WebGLRenderer()
        renderer.setSize(width, height)
        container.appendChild(renderer.domElement.asInstanceOf[dom.Node])

        val controls = new OrbitControls(camera, renderer.domElement)
        controls.enableDamping = true
        controls.dampingFactor = 0.1

        // WASD movement setup
        val keys = scala.collection.mutable.Map[String, Boolean](
            "KeyW" -> false,
            "KeyA" -> false,
            "KeyS" -> false,
            "KeyD" -> false
        )

        val moveSpeed = 5.0

        dom.window.addEventListener("keydown", (e: dom.KeyboardEvent) =>
            val keyCode = e.asInstanceOf[js.Dynamic].code.asInstanceOf[String]
            if keys.contains(keyCode) then keys(keyCode) = true
        )

        dom.window.addEventListener("keyup", (e: dom.KeyboardEvent) =>
            val keyCode = e.asInstanceOf[js.Dynamic].code.asInstanceOf[String]
            if keys.contains(keyCode) then keys(keyCode) = false
        )

        var prevTime = dom.window.performance.now()

        // Handle window resize
        dom.window.addEventListener("resize", (e: dom.Event) =>
            width = dom.window.innerWidth.toInt
            height = dom.window.innerHeight.toInt
            val cameraDynamic = camera.asInstanceOf[js.Dynamic]
            cameraDynamic.aspect = width.toDouble / height.toDouble
            camera.updateProjectionMatrix()
            renderer.setSize(width, height)
        )

        val geometry = new BoxGeometry(1, 1, 1)
        val material = new MeshNormalMaterial()
        val cube = new Mesh(geometry, material)
        scene.add(cube)

        camera.position.z = 3

        var animate: js.Function1[Double, Unit] = null
        animate = (time: Double) =>
            val currentTime = dom.window.performance.now()
            val delta = (currentTime - prevTime) / 1000.0 // convert to seconds
            prevTime = currentTime

            // WASD movement
            val direction = new Vector3()
            if keys("KeyW") then direction.z -= 1
            if keys("KeyS") then direction.z += 1
            if keys("KeyA") then direction.x -= 1
            if keys("KeyD") then direction.x += 1

            if direction.lengthSq() > 0 then
                direction.normalize()
                // Move relative to camera orientation
                val cameraDynamic = camera.asInstanceOf[js.Dynamic]
                val quaternion = cameraDynamic.quaternion.asInstanceOf[js.Dynamic]
                direction.applyQuaternion(quaternion)
                // Keep Y movement zero for horizontal ground movement
                direction.y = 0
                camera.position.addScaledVector(direction, moveSpeed * delta)

            cube.rotation.x = cube.rotation.x + 0.01
            cube.rotation.y = cube.rotation.y + 0.01

            controls.update()
            renderer.render(scene, camera)
            dom.window.requestAnimationFrame(animate)

        dom.window.requestAnimationFrame(animate)
