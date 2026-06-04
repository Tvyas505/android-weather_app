package com.example.weatherapp


import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val etCity=findViewById<EditText>(R.id.etCity)
        val btnSearch=findViewById<Button>(R.id.btnSubmit)
        val tvWeatherInfo=findViewById<TextView>(R.id.weatherInfo)

        btnSearch.setOnClickListener {
            val city=etCity.text.toString()

            CoroutineScope(Dispatchers.IO).launch {
                try {
                    val response = RetrofitInstance.api.getWeather(
                        city,
                        "YourApiKey"
                    )
                    runOnUiThread {
                        tvWeatherInfo.text = """
                           City: ${response.name}
                           Temperature: ${response.main.temp}°C
                           Min: ${response.main.temp_min}°C
                           Max: ${response.main.temp_max}°C
                           Humidity: ${response.main.humidity}%
                            Condition: ${response.weather[0].description}
                        Wind:${response.wind.speed}km/h
                      """.trimIndent()
                    }
                }
                catch(e: Exception) {
                    runOnUiThread {
                        tvWeatherInfo.text = "Error:City not found!"
                    }

                }
            }

        }
    }
}