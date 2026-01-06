
//--------------------------------
open class Person(protected var name:String,private var id:Int,)
{
    open fun introduce()
    {
        println("hello person $name and your id is $id")
    }

}
class Student(name:String="unknown Std",id:Int):Person(name,id)
{
    private var grades=mutableListOf<Int>();
    fun addGrade(grade:Int):Unit
    {
        if(grade>=0&&grade<=100)
        {
            grades.add(grade);
        }
        println("the grade must be positive number and above or equal zero and must be less than or equal 100");
        return;
    }
    fun removeGrade(grade:Int):Unit
    {
        var stateOfExists=false;
        if(grade in 0..100)
        {
            grades.removeIf{
                it->
                stateOfExists=true;
                it==grade;
            }
            if(!stateOfExists)
            {
                println("the grade is ot exits");
                return;
            }
        }
        println("the grade must be positive number and above or equal zero and must be less than or equal 100");
        return;
    }
    fun calcAvg():Double
    {
        if(grades.size<=0)
        {
            println("there is no grades to calc the average");
            return 0.0;
        }
        var sum=grades.sum();
        return sum.toDouble()/grades.size;
    }
    override fun introduce()
    {
        super.introduce();
        println("your averaage of marks is:${this.calcAvg()}");
    }
}
class Teacher(userName:String,userId:Int,private var subject:String="General"):Person(userName,userId)
{

    fun addNewGradeToStd(std:Student,grade:Int):Unit
    {
        if(grade in 0..100)
        {
            std.addGrade(grade)
        }
        else
        {
            println("the grade is not be valid grade");
            return;
        }
    }
    fun printStdGradesAndAvg(std:Student):String
    {
        var getAvg=std.calcAvg();
        if(getAvg>=60)
        {
            return "passed";
        }
        else
        {
            return  "failed";
        }
    }

    override fun introduce() {
        println("i'm teacher  of ${this.subject}")
        super.introduce();
    }
}
fun main()
{

val stdOne=Student("ahmed",1);
    val stdTwo=Student("mohamed",2);
    var teacherOne=Teacher("mr yasser",3,"arabic");
    teacherOne.addNewGradeToStd(stdOne,23);
    teacherOne.addNewGradeToStd(stdOne,100)
    teacherOne.addNewGradeToStd(stdTwo,50);
    stdOne.introduce();
    stdTwo.introduce();
    teacherOne.introduce();
    var state=teacherOne.printStdGradesAndAvg(stdOne);
    var stateTwo=teacherOne.printStdGradesAndAvg(stdTwo);
    println(state);
    println(stateTwo);
}