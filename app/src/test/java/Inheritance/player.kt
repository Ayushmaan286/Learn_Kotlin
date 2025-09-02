package Inheritance

class player(name:String, age:Int): person(name,age){
    fun shoot()
    {
        println("$name shoots the ball at the age of $age")
    }
}