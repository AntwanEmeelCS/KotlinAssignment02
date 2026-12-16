abstract class Shape(val color:String){
    abstract fun getArea(): Double;
    override fun toString(): String {
        return "Shape of color : $color";
    }
}

class Rectangle_Q4(val length:Int, val width:Int, color:String): Shape(color) {
    override fun getArea(): Double {
        return (length*width).toDouble();
    }
    override fun toString(): String {
        return "Rectangle of length : $length, width : $width, Area: ${getArea()}.";
    }
}

class Triangle_Q4(val base:Int, val height:Int, color:String): Shape(color) {
    override fun getArea(): Double {
        return (0.5*base*height).toDouble();
    }
    override fun toString(): String {
       return "Triangle of base : $base, height : $height, Area: ${getArea()}.";
    }
}

fun main()
{
    val triangle1: Triangle_Q4 = Triangle_Q4(4,2,"blue");
    val triangle2: Triangle_Q4 = Triangle_Q4(3,6,"red");
    val rectangle1: Rectangle_Q4 = Rectangle_Q4(6,3,"Brown");
    val shapes:MutableList<Shape> = mutableListOf(triangle1, triangle2, rectangle1);
    for(shape in shapes){
        println(shape.toString());
    }
}