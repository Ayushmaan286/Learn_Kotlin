package com.example.kotlinlearn2

fun main()
{
    var obj=Car("bmw",2023,"red")
    println(obj.brand)
    println(obj.color)
    println(obj.year)

    val obj1=Car("mercedes",2024,"black")
    println(obj1.brand)
    println(obj1.year)
    println(obj1.color)
}