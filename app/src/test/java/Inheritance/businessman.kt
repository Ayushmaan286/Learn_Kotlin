package Inheritance

class businessman(name:String,age:Int): person(name,age) {
    fun run_business()
    {
        println("$name is running business at age of $age")

    }
}