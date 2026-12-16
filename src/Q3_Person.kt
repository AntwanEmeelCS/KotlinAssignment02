abstract class Person(val name: String, val address: String) {
    override fun toString(): String {
        return "Person(name=$name, address=$address)";
    }
}

class Student(name: String, address: String) : Person(name, address) {
    init {
        println("SUCCESS: Student(name=$name, address=$address) created successfully.");
    }
    override fun toString(): String {
        return "Student(name=$name, address=$address)";
    }

    var numCourses: Int = 0
            private set;
    val courses: MutableList<String> = mutableListOf();
    val grades: MutableList<Int> = mutableListOf();

    fun addCourseGrade(course: String, grade: Int) {
        //the given documentation didn't enforce uniqueness of course names,
        //just like the Teacher class.
        numCourses++;
        courses.add(course);
        grades.add(grade);
        println("SUCCESS: Course $course with Grade $grade added successfully.");
    }

    fun printGrades(){
        println("---------------");
        println(this.toString());
        println("Student has $numCourses courses.");
        for(i in 0..numCourses-1){
            println("Course Name: ${courses[i]}, Grade: ${grades[i]}");
        }
        println("---------------");
    }

    fun getAverageGrades(): Double{
        if(numCourses == 0)
        {
            return 0.0;
        }
        else{
            var sum: Double = 0.0;
            for(grade in grades){
                sum += grade;
            }
            return sum/numCourses;
        }
    }
}

class Teacher(name: String, address: String) : Person(name, address) {
    init {
        println("SUCCESS: Teacher(name=$name, address=$address) created successfully.");
    }
    override fun toString(): String {
        return "Teacher(name=$name, address=$address)";
    }

    var numCourses: Int = 0
            private set;
    val courses: MutableList<String> = mutableListOf();

    fun addCourse(course: String): Boolean{
        if(courses.contains(course.trim()))
        {
            println("ERROR: Course $course already added for this teacher.");
            return false;
        }
        else
        {
            numCourses++;
            courses.add(course.trim());
            println("SUCCESS: Course $course added successfully.");
            return true;
        }
    }

    fun removeCourse(course: String): Boolean{
        if(courses.contains(course.trim())) {
            numCourses--;
            courses.remove(course.trim());
            println("SUCCESS: Course $course removed successfully.");
            return true;
        }
        else
        {
            println("ERROR: Course $course could not be found.");
            return false;
        }
    }
}

fun main()
{
    val student = Student("Antwan", "Cairo");
    student.addCourseGrade("Flutter C20", 70);
    student.addCourseGrade("Kotlin C20", 80);
    student.printGrades();
    println(student.toString() + "has an average grade ${student.getAverageGrades()}");
    println("---------------------------------");
    val teacher = Teacher("Ahmed", "Cairo");
    println("Teacher: ${teacher.toString()} has initially ${teacher.numCourses}");
    teacher.addCourse("Flutter C20, Group #1");//success
    teacher.addCourse("Flutter C20, Group #1");//fails
    teacher.addCourse("Flutter C21, Group #2");//success
    teacher.removeCourse("Flutter C20, Group #1");//success
    teacher.removeCourse("Swift C20, Group #1");//fails
}