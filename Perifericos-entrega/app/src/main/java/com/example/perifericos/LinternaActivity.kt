package com.example.perifericos

import android.Manifest
import android.content.pm.PackageManager
import android.hardware.camera2.CameraManager
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.example.perifericos.databinding.ActivityLinternaBinding

class LinternaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLinternaBinding
    private lateinit var cameraManager: CameraManager
    private var cameraId: String? = null
    private var isFlashOn = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ViewBinding
        binding = ActivityLinternaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inicializar CameraManager
        cameraManager = getSystemService(CAMERA_SERVICE) as CameraManager

        // Obtener el ID de la cámara con flash
        cameraId = cameraManager.cameraIdList.firstOrNull { id ->
            cameraManager.getCameraCharacteristics(id)
                .get(android.hardware.camera2.CameraCharacteristics.FLASH_INFO_AVAILABLE) == true
        }

        // Pedir permiso de cámara si no está concedido
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
            != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.CAMERA), 100)
        }

        // Listener del botón
        binding.linterna.setOnClickListener {
            toggleFlash()
        }
    }

    private fun toggleFlash() {
        if (cameraId != null) {
            isFlashOn = !isFlashOn
            try {
                cameraManager.setTorchMode(cameraId!!, isFlashOn)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
