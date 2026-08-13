package com.mdi2.mypractice2

import java.security.KeyStore

fun main(){
    val schoolName = "SDGKU"
    var myAge = 20

    println(schoolName)
    println(myAge)

    myAge = 21
    println(myAge)

   println("++ Challenge 1 ++")
    val myCountry = "México"
    var myCourse = 101

    println(myCountry)
    println(myCourse)

    val birthYear = 2005
    var favoriteFood = "Sushi"

    println(birthYear)
    println(favoriteFood)

    favoriteFood = "Pizza"

    println(favoriteFood)

    println(" ++ Data Types ++")
    // string two ways to uses
    val  fullName: String = "Ainy"
    val fullName2 = "Ainy CM"

    println(fullName)
    println(fullName2)

        // number
    val age: Int = 27
    val age2 = 22

    println(age)
    println(age2)

    // booleam
    val isVerified: Boolean = true
    val isVerified2 = false

    println(isVerified)
    println(isVerified2)

    // float and double
    val productPrice: Float = 19.99f
    val productPrice2 = 24.99f

    val rating: Double = 4.8
    val rating2 = 3.5

    println(productPrice)
    println(productPrice2)
    println(rating)
    println(rating2)

    // list
    val colors : List<String> = listOf("Maroon","Pink","Lavander")
    println(colors)
    println(colors[0])

    println("++ Challenge 2 ++")
    val name= "Ainy"
    val cohort = 11
    val student = true
    val height: Double = 5.4
    val apps : List<String> = listOf("Whatsapp","Instagram","Tiktok")

    println(name)
    println(cohort)
    println(student)
    println(height)
    println(apps)
    // string templates
    println("My fav apps $apps and i like $colors")

    println("++ Challenge 3 ++")
    val myCar = "Nissan 350z"
    var myMovie = "Coraline"
    val myCat = "Panfilo"
    var myFavBand = "Skillet"
    println("Hi, my dream car is a $myCar, I have a cat named $myCat, my favorite movie is $myMovie, and my favorite band is $myFavBand.")

    println("++ C1ontrol Structures ++")
    if (myAge >= 18){
        println("Adult")
    } else {
        println("Minor")
    }

    val grade = "A"
    when (grade){
        "A" -> ""

    }

    println("++ Challenge 4 ++")
    val number = 4
    val subjects: List<String> = listOf("Kotlin", "Android Studio", "DB", "UX Design")

    if (number >= 0){
        println("$number is Positive")
    } else {
        println("$number is Negative")
    }

    println("Numbers 1 to 10: ")
    for (i in 1..10){
        println(i)
    }
    println()

    println("Subjects:")
    for (subject in subjects) {
        println("- $subject")
    }
    println()

    println("++ Challenge 5 ++")
    var gpa: Double = 3.5

    if (gpa >= 2.0){
        println("Pass")
    } else {
        println("Fail")
    }

    when (gpa){
        in 3.5..4.0 -> println("A")
         in 3.0..3.49 -> println("b")
         in 2.5..2.99 -> println("c")
         in 2.0..2.49 -> println("D")
        else -> println("F")


    }

}