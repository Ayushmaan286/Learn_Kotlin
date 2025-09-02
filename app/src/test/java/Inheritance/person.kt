package Inheritance

open class person(var name:String, var age:Int) {

    //be default kotlin me saari classes final hoti hain to ek class ko agar inherit krana hai to
    // to usko open bnana pdta jisse baaki saari class usko inherit kr paye

    init{
        //ye function automatically chlta hai jaise hi object create hota hai
        //
        println("the name of the person is: $name ")
        println("the age of the person is: $age")
    }
    fun walk()
    {
        println("$name is walking")
    }
    fun eat()
    {
        println("$name is eating")
    }
    fun year()
    {
        if(age>18)
            println("$name is above 18")
        else
            println("$name is below 18")
    }
}