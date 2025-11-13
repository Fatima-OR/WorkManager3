package com.hydration.workmanager3

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.work.OneTimeWorkRequest
import androidx.work.WorkManager
import androidx.work.WorkInfo
import androidx.work.Data

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val buttonCalculate = findViewById<Button>(R.id.btnCalculate)
        buttonCalculate.setOnClickListener {
            startCalculation()
        }
    }

    private fun startCalculation() {
        // Créer un Worker
        val calculationWork = OneTimeWorkRequest.Builder(CalculationWorker::class.java)
            .setInputData(Data.Builder().putInt("N", 100).build()) // optionnel
            .build()

        // Lancer le Worker
        WorkManager.getInstance(this).enqueue(calculationWork)

        // Suivre le statut et afficher le résultat
        WorkManager.getInstance(this).getWorkInfoByIdLiveData(calculationWork.id)
            .observe(this) { workInfo ->
                if (workInfo != null && workInfo.state == WorkInfo.State.SUCCEEDED) {
                    val result = workInfo.outputData.getInt("result", 0)
                    Toast.makeText(this, "Résultat : $result", Toast.LENGTH_LONG).show()
                }
            }
    }
}