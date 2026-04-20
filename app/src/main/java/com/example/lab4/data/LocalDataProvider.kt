package com.example.lab4.data

import com.example.lab4.R

object LocalDataProvider {
    val places = listOf(
        // Кофейни
        Place(1, R.string.coffee_1, R.string.desc_coffee_1, R.drawable.img_coffee_1, CityCategory.Coffee),
        Place(2, R.string.coffee_2, R.string.desc_coffee_2, R.drawable.img_coffee_2, CityCategory.Coffee),
        Place(3, R.string.coffee_3, R.string.desc_coffee_3, R.drawable.img_coffee_3, CityCategory.Coffee),
        Place(4, R.string.coffee_4, R.string.desc_coffee_4, R.drawable.img_coffee_4, CityCategory.Coffee),
        Place(5, R.string.coffee_5, R.string.desc_coffee_5, R.drawable.img_coffee_5, CityCategory.Coffee),

        // Парки
        Place(6, R.string.park_1, R.string.desc_park_1, R.drawable.img_park_1, CityCategory.Parks),
        Place(7, R.string.park_2, R.string.desc_park_2, R.drawable.img_park_2, CityCategory.Parks),
        Place(8, R.string.park_3, R.string.desc_park_3, R.drawable.img_park_3, CityCategory.Parks),
        Place(9, R.string.park_4, R.string.desc_park_4, R.drawable.img_park_4, CityCategory.Parks),
        Place(10, R.string.park_5, R.string.desc_park_5, R.drawable.img_park_5, CityCategory.Parks),

        // Рестораны
        Place(11, R.string.rest_1, R.string.desc_rest_1, R.drawable.img_rest_1, CityCategory.Restaurants),
        Place(12, R.string.rest_2, R.string.desc_rest_2, R.drawable.img_rest_2, CityCategory.Restaurants),
        Place(13, R.string.rest_3, R.string.desc_rest_3, R.drawable.img_rest_3, CityCategory.Restaurants),
        Place(14, R.string.rest_4, R.string.desc_rest_4, R.drawable.img_rest_4, CityCategory.Restaurants),
        Place(15, R.string.rest_5, R.string.desc_rest_5, R.drawable.img_rest_5, CityCategory.Restaurants)
    )
}