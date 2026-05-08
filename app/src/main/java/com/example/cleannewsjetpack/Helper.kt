package com.example.cleannewsjetpack

open class Vehicle(val name:String, val noOfWheels:Int){
    open fun move(){
        println("Vehicle is moving on $name")
    }

    open fun  stop(){
        println("Vehicle is stopped by ${noOfWheels.toString()}")
    }

}


class Car(name:String, noOfWheels:Int, val color:String): Vehicle(name, noOfWheels){
    override fun move() {
        super.move()
    }

    override fun stop() {
        super.stop()
    }
}