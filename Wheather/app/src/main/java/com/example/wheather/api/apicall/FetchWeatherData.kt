package com.example.wheather.api.apicall

import com.example.wheather.api.apicontent.WeatherApp
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.example.wheather.databinding.ActivityMainBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import com.example.wheather.R


fun FetchWeatherData(binding: ActivityMainBinding,city: String){
//    val API = "9e4196fae4b9c5a33757898e412ffd37"
    val baseURL = "https://api.openweathermap.org/data/2.5/"

    val retrofit = Retrofit.Builder().addConverterFactory(GsonConverterFactory.create())
        .baseUrl(baseURL)
        .build()
        .create(ApiInterface::class.java)

    val response = retrofit.gatWhetherData(city,"9e4196fae4b9c5a33757898e412ffd37","metric")
    response.enqueue(object : Callback<WeatherApp>{
        override fun onResponse(call: Call<WeatherApp>, response: Response<WeatherApp>) {
            val responseBody = response.body()
            if (response.isSuccessful && responseBody!=null){
                val temperature = responseBody.main.temp.toString()
                val humidity = responseBody.main.humidity
                val windSpeed  = responseBody.wind.speed
                val sunRise = responseBody.sys.sunrise.toLong()
                val sunSet = responseBody.sys.sunset.toLong()
                val seaLevel = responseBody.main.sea_level
                val condition = responseBody.weather.firstOrNull()?.main?:"Unknown"
                val maxTemp = responseBody.main.temp_max
                val minTemp = responseBody.main.temp_min

                 binding.temprature.text = "$temperature °C"
                binding.humidity.text = "$humidity %"
                binding.windSpeed.text = "$windSpeed m/s"
                binding.sunrise.text = "${time(sunRise)}"
                binding.sunset.text = "${time(sunSet)}"
                binding.seaLevel.text = "$seaLevel hPa"
                binding.wheather.text = "$condition"
                binding.maxTemp.text = "Max: ${maxTemp} °C"
                binding.minTemp.text = "Min: ${minTemp} °C"
                binding.tempDay.text = dayName(System.currentTimeMillis())
                binding.tempDate.text = dateName()
                binding.location.text = "$city"

//                Log.d("TAG", "onResponce: $temperature")
                changingBackgroundOnCondition(condition)
            }

        }

        override fun onFailure(call: Call<WeatherApp>, t: Throwable) {
            t.printStackTrace() // or log the error
            // Show error to user maybe:
            binding.wheather.text = "Failed to fetch data"
        }
        fun changingBackgroundOnCondition(condition:String) {
            when(condition){
                "Clear Sky","Sunny","Clear"->{
                    binding.root.setBackgroundResource(R.drawable.sunny_background)
                    binding.lottieAnimationView.setAnimation(R.raw.sun)
                }
                "Partly Cloud","Clouds","Overcast","Mist","Foggy"->{
                    binding.root.setBackgroundResource(R.drawable.colud_background)
                    binding.lottieAnimationView.setAnimation(R.raw.cloud)

                }
                "Light Rain","Drizzle","Moderate Rain","Shower","Shower","Heavy Rain"->{
                    binding.root.setBackgroundResource(R.drawable.rain_background)
                    binding.lottieAnimationView.setAnimation(R.raw.rain)
                }
                "Light Snow","Moderate Snow","Heavy Snow","Blizzard"->{
                    binding.root.setBackgroundResource(R.drawable.snow_background)
                    binding.lottieAnimationView.setAnimation(R.raw.snow)
                }
            }
            binding.lottieAnimationView.playAnimation()
        }

    })
}


fun dayName(timeStamp: Long): String{
    val sdf = SimpleDateFormat("EEEE", Locale.getDefault())
    return sdf.format((Date()))
}

fun time(timeStamp: Long): String{
    val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())
    return sdf.format((Date(timeStamp*1000)))
}

fun dateName(): String{
    val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    return sdf.format((Date()))
}


