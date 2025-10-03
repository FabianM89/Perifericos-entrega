package com.example.perifericos

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.perifericos.databinding.ActivityAcelerometroBinding

class AcelerometroActivity : AppCompatActivity(), SensorEventListener {

    private lateinit var binding: ActivityAcelerometroBinding
    private lateinit var sensorManager: SensorManager
    private var accelerometer: Sensor? = null
    private var isListening = false  // Para activar/desactivar con el botón

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAcelerometroBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inicializar sensor
        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager
        accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

        // Botón que activa o desactiva la lectura del acelerómetro
        binding.acelerometro.setOnClickListener {
            if (isListening) {
                sensorManager.unregisterListener(this)
                binding.valores.text = "Acelerómetro detenido"
                binding.acelerometro.text = "Iniciar Acelerómetro"
            } else {
                accelerometer?.also { sensor ->
                    sensorManager.registerListener(this, sensor, SensorManager.SENSOR_DELAY_NORMAL)
                }
                binding.acelerometro.text = "Detener Acelerómetro"
            }
            isListening = !isListening
        }
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event?.sensor?.type == Sensor.TYPE_ACCELEROMETER) {
            val x = event.values[0]
            val y = event.values[1]
            val z = event.values[2]

            binding.valores.text = "X=%.2f, Y=%.2f, Z=%.2f".format(x, y, z)
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
        // No lo usamos aquí
    }

    override fun onPause() {
        super.onPause()
        if (isListening) {
            sensorManager.unregisterListener(this)
        }
    }
}
