import kotlin.math.sqrt

abstract class GeometricObject(val color: String="white", val filled: Boolean = false) {
    override fun toString(): String {
        return "Shape with color: $color, filled: $filled";
    }
}

//suffix Q2 distinguishes the following classes from others in Q4
class Triangle_Q2(val side1: Double=1.0, val side2: Double=1.0, val side3: Double=1.0,
                  color: String="white", filled: Boolean = false): GeometricObject(color,filled)
{
    override fun toString(): String {
        return "Triangle with sides $side1, $side2, $side3";
    }

    fun getPerimeter(): Double {
        return side1 + side2 + side3;
    }

    fun getArea(): Double {
        val s=(side1 + side2 + side3) / 2;
        return sqrt(s*(s-side1)*(s-side2)*(s-side3));
    }
}

class Rectangle_Q2(val height: Double, val width: Double, color: String="white", filled: Boolean = false): GeometricObject(color,filled) {
    override fun toString(): String {
        return "Rectangle with height $height, width $width.";
    }

    fun getPerimeter(): Double {
        return 2*(height+width);
    }
    fun getArea(): Double {
        return width * height;
    }
}

fun main()
{
    val triangle: Triangle_Q2=Triangle_Q2(13.0, 14.0, 15.0, "red");//filled defaults to false
    println("Area: ${triangle.getArea()}");
    println("Perimeter: ${triangle.getPerimeter()}");
    println(triangle.toString());
    println("-------------");
    val rectangle: Rectangle_Q2=Rectangle_Q2(12.0,5.0,"yellow", true);
    println("Area: ${rectangle.getArea()}");
    println("Perimeter: ${rectangle.getPerimeter()}");
    println(rectangle.toString());
}
