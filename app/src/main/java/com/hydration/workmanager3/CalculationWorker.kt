package com.hydration.workmanager3

import android.content.Context
import androidx.work.Worker
import androidx.work.WorkerParameters
import androidx.work.Data
import android.util.Log

class CalculationWorker(context: Context, workerParams: WorkerParameters) : Worker(context, workerParams) {

    override fun doWork(): Result {
        try {
            // Récupérer N depuis les inputData (optionnel)
            val n = inputData.getInt("N", 100)

            // Calculer la somme de 1 à N
            var sum = 0
            for (i in 1..n) {
                sum += i
            }

            Log.d("CalculationWorker", "Somme calculée : $sum")

            // Retourner le résultat via Data
            val output = Data.Builder()
                .putInt("result", sum)
                .build()

            return Result.success(output)
        } catch (e: Exception) {
            e.printStackTrace()
            return Result.failure()
        }
    }
}