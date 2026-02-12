package com.astroshree.solution

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import tk.nuty.swisseph.*
import java.io.File
import java.io.FileOutputStream

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Ek simple layout create karte hain result dikhane ke liye
        val tv = TextView(this)
        setContentView(tv)

        // 1. Ephemeris files ko assets se internal storage mein copy karein
        copyAssetsToInternal()

        // 2. Swiss Ephemeris Engine setup karein
        val sw = SwissEph()
        val path = File(filesDir, "ephe").absolutePath
        sw.swe_set_ephe_path(path)

        // 3. Current Sun Position Calculate karein
        val sd = SweDate() // Aaj ki date
        val res = DoubleArray(6)
        val error = StringBuffer()

        // Calculation
        sw.swe_calc_ut(sd.julDay, SweConst.SE_SUN, SweConst.SEFLG_SWIEPH, res, error)

        // Result dikhayein
        tv.text = "Jai Shree Ram!\n\nSun Longitude: ${res[0]}°"
    }

    private fun copyAssetsToInternal() {
        val folder = File(filesDir, "ephe")
        if (!folder.exists()) folder.mkdirs()

        val files = arrayOf("sepl_18.se1", "semo_18.se1", "sefstars.txt")
        files.forEach { fileName ->
            val destFile = File(folder, fileName)
            if (!destFile.exists()) {
                assets.open("ephe/$fileName").use { input ->
                    FileOutputStream(destFile).use { output ->
                        input.copyTo(output)
                    }
                }
            }
        }
    }
}