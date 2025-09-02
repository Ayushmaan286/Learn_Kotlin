package Inheritance

class teacher(name: String,age:Int): person(name,age) {
    fun teach()
    {
        println("$name teaches at school at the age of $age")
    }

}