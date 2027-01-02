package com.lvmu.livematting

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.content.ContextCompat
import com.lvmu.livematting.camera.CameraController
import com.lvmu.livematting.gl.MattingGLSurfaceView
import com.lvmu.livematting.ui.MattingScreen

class MainActivity : ComponentActivity() {

    private lateinit var glView: MattingGLSurfaceView
    private lateinit var controller: CameraController

    private var fps by mutableIntStateOf(0)
    private var backend by mutableStateOf("")
    private var holeRatio by mutableFloatStateOf(1f)
    private var buffered by mutableIntStateOf(0)
    private var refreshMs by mutableLongStateOf(0L)

    private val mainHandler = Handler(Looper.getMainLooper())

    private val permissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) {
                controller.start()
            } else {
                Toast.makeText(this, "未授予相机权限，无法使用", Toast.LENGTH_LONG).show()
                Log.e("LiveMatting", "未授予相机权限")
                finish()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        glView = MattingGLSurfaceView(this)
        controller = CameraController(applicationContext, this, glView.renderer)

        glView.renderer.onFps = { value -> mainHandler.post { fps = value } }
        controller.onBackendChanged = { text -> mainHandler.post { backend = text } }
        controller.onRestorerStats = { hole, buf, ms ->
            mainHandler.post {
                holeRatio = hole
                buffered = buf
                refreshMs = ms
            }
        }
        glView.renderer.addOnSurfaceTextureReady { st ->
            Log.i("LiveMatting", "SurfaceTexture 就绪: $st")
        }

        setContent {
            MaterialTheme {
                MattingScreen(
                    glView = glView,
                    controller = controller,
                    fps = fps,
                    backend = backend,
                    holeRatio = holeRatio,
                    buffered = buffered,
                    refreshMs = refreshMs,
                )
            }
        }

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
            == PackageManager.PERMISSION_GRANTED
        ) {
            controller.start()
        } else {
            permissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    override fun onResume() {
        super.onResume()
        glView.onResume()
        // 兜底：GL context 重建换过 SurfaceTexture 时确保相机重绑（正常路径已由一次性监听完成）
        mainHandler.post { controller.retryBind() }
    }

    override fun onPause() {
        super.onPause()
        glView.onPause()
    }

    override fun onDestroy() {
        super.onDestroy()
        controller.shutdown()
        glView.renderer.release()
    }
}
