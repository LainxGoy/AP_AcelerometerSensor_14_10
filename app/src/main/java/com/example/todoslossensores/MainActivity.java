package com.example.todoslossensores;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements SensorEventListener {

    // Acelerómetro
    TextView xAcel, yAcel, zAcel, estadoAcel;
    TextView magnitudAcel, precisionAcel, timestampAcel, nombreAcel, vendorAcel, versionAcel, potenciaAcel, rangoAcel;

    // Giroscopio
    TextView xGiro, yGiro, zGiro;
    TextView magnitudGiro, precisionGiro, timestampGiro, nombreGiro, vendorGiro, versionGiro, potenciaGiro, rangoGiro;

    // Magnetómetro
    TextView xMag, yMag, zMag;
    TextView magnitudMag, azimutMag, precisionMag, timestampMag, nombreMag, vendorMag, versionMag, potenciaMag, rangoMag;

    SensorManager sensorManager;
    Sensor acelerometro, giroscopio, magnetometro;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);

        // Sensores
        acelerometro = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        giroscopio = sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE);
        magnetometro = sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD);

        if (acelerometro == null) Toast.makeText(this, "Sin acelerómetro", Toast.LENGTH_SHORT).show();
        if (giroscopio == null) Toast.makeText(this, "Sin giroscopio", Toast.LENGTH_SHORT).show();
        if (magnetometro == null) Toast.makeText(this, "Sin magnetómetro", Toast.LENGTH_SHORT).show();

        // Inicializar vistas acelerómetro
        xAcel = findViewById(R.id.xAcel);
        yAcel = findViewById(R.id.yAcel);
        zAcel = findViewById(R.id.zAcel);
        estadoAcel = findViewById(R.id.estadoAcel);
        magnitudAcel = findViewById(R.id.magnitudAcel);
        precisionAcel = findViewById(R.id.precisionAcel);
        timestampAcel = findViewById(R.id.timestampAcel);
        nombreAcel = findViewById(R.id.nombreAcel);
        vendorAcel = findViewById(R.id.vendorAcel);
        versionAcel = findViewById(R.id.versionAcel);
        potenciaAcel = findViewById(R.id.potenciaAcel);
        rangoAcel = findViewById(R.id.rangoAcel);

        // Inicializar vistas giroscopio
        xGiro = findViewById(R.id.xGiro);
        yGiro = findViewById(R.id.yGiro);
        zGiro = findViewById(R.id.zGiro);
        magnitudGiro = findViewById(R.id.magnitudGiro);
        precisionGiro = findViewById(R.id.precisionGiro);
        timestampGiro = findViewById(R.id.timestampGiro);
        nombreGiro = findViewById(R.id.nombreGiro);
        vendorGiro = findViewById(R.id.vendorGiro);
        versionGiro = findViewById(R.id.versionGiro);
        potenciaGiro = findViewById(R.id.potenciaGiro);
        rangoGiro = findViewById(R.id.rangoGiro);

        // Inicializar vistas magnetómetro
        xMag = findViewById(R.id.xMag);
        yMag = findViewById(R.id.yMag);
        zMag = findViewById(R.id.zMag);
        magnitudMag = findViewById(R.id.magnitudMag);
        azimutMag = findViewById(R.id.azimutMag);
        precisionMag = findViewById(R.id.precisionMag);
        timestampMag = findViewById(R.id.timestampMag);
        nombreMag = findViewById(R.id.nombreMag);
        vendorMag = findViewById(R.id.vendorMag);
        versionMag = findViewById(R.id.versionMag);
        potenciaMag = findViewById(R.id.potenciaMag);
        rangoMag = findViewById(R.id.rangoMag);

        // Mostrar info estática de cada sensor
        if (acelerometro != null) mostrarInfoSensor(acelerometro, nombreAcel, vendorAcel, versionAcel, potenciaAcel, rangoAcel);
        if (giroscopio != null) mostrarInfoSensor(giroscopio, nombreGiro, vendorGiro, versionGiro, potenciaGiro, rangoGiro);
        if (magnetometro != null) mostrarInfoSensor(magnetometro, nombreMag, vendorMag, versionMag, potenciaMag, rangoMag);
    }

    private void mostrarInfoSensor(Sensor sensor, TextView nombre, TextView vendor, TextView version, TextView potencia, TextView rango) {
        nombre.setText("Sensor: " + sensor.getName());
        vendor.setText("Fabricante: " + sensor.getVendor());
        version.setText("Versión: " + sensor.getVersion());
        potencia.setText(String.format("Consumo: %.1f mA", sensor.getPower()));
        rango.setText(String.format("Rango máximo: %.1f", sensor.getMaximumRange()));
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (acelerometro != null)
            sensorManager.registerListener(this, acelerometro, SensorManager.SENSOR_DELAY_NORMAL);
        if (giroscopio != null)
            sensorManager.registerListener(this, giroscopio, SensorManager.SENSOR_DELAY_NORMAL);
        if (magnetometro != null)
            sensorManager.registerListener(this, magnetometro, SensorManager.SENSOR_DELAY_NORMAL);
    }

    @Override
    protected void onPause() {
        super.onPause();
        sensorManager.unregisterListener(this);
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        int tipo = event.sensor.getType();
        long timestamp = event.timestamp;

        switch (tipo) {
            case Sensor.TYPE_ACCELEROMETER:
                float ax = event.values[0], ay = event.values[1], az = event.values[2];
                double magnitudA = Math.sqrt(ax * ax + ay * ay + az * az);
                xAcel.setText(String.format("X: %.2f", ax));
                yAcel.setText(String.format("Y: %.2f", ay));
                zAcel.setText(String.format("Z: %.2f", az));
                magnitudAcel.setText(String.format("Magnitud: %.2f m/s²", magnitudA));
                timestampAcel.setText("Timestamp: " + timestamp);
                if (magnitudA > 11)
                    estadoAcel.setText("¡Movimiento fuerte detectado!");
                else if (magnitudA < 9)
                    estadoAcel.setText("Teléfono inclinado.");
                else
                    estadoAcel.setText("Estable.");
                break;

            case Sensor.TYPE_GYROSCOPE:
                float gx = event.values[0], gy = event.values[1], gz = event.values[2];
                double magnitudG = Math.sqrt(gx * gx + gy * gy + gz * gz);
                xGiro.setText(String.format("X: %.2f", gx));
                yGiro.setText(String.format("Y: %.2f", gy));
                zGiro.setText(String.format("Z: %.2f", gz));
                magnitudGiro.setText(String.format("Velocidad total: %.2f rad/s", magnitudG));
                timestampGiro.setText("Timestamp: " + timestamp);
                break;

            case Sensor.TYPE_MAGNETIC_FIELD:
                float mx = event.values[0], my = event.values[1], mz = event.values[2];
                double magnitudM = Math.sqrt(mx * mx + my * my + mz * mz);
                xMag.setText(String.format("X: %.2f", mx));
                yMag.setText(String.format("Y: %.2f", my));
                zMag.setText(String.format("Z: %.2f", mz));
                magnitudMag.setText(String.format("Campo total: %.2f μT", magnitudM));
                timestampMag.setText("Timestamp: " + timestamp);
                // Calcular azimut aproximado (dirección magnética)
                double azimut = Math.toDegrees(Math.atan2(my, mx));
                azimutMag.setText(String.format("Azimut: %.1f°", azimut));
                break;
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
        String textoPrecision = "Precisión: ";
        switch (accuracy) {
            case SensorManager.SENSOR_STATUS_ACCURACY_HIGH:
                textoPrecision += "Alta";
                break;
            case SensorManager.SENSOR_STATUS_ACCURACY_MEDIUM:
                textoPrecision += "Media";
                break;
            case SensorManager.SENSOR_STATUS_ACCURACY_LOW:
                textoPrecision += "Baja";
                break;
            case SensorManager.SENSOR_STATUS_UNRELIABLE:
                textoPrecision += "No confiable";
                break;
            default:
                textoPrecision += "Desconocida";
        }

        int tipo = sensor.getType();
        if (tipo == Sensor.TYPE_ACCELEROMETER) precisionAcel.setText(textoPrecision);
        else if (tipo == Sensor.TYPE_GYROSCOPE) precisionGiro.setText(textoPrecision);
        else if (tipo == Sensor.TYPE_MAGNETIC_FIELD) precisionMag.setText(textoPrecision);
    }
}
