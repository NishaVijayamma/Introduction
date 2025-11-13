package exercise3;
// Create a class Student

public class Student {
    // Set attribute
    private String name;
    private int grade;

    // Constructor
    public Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    //Create a method " promote" which increases the grade by 1
    public void promote()
    {
        grade= grade+1;
    }
    // Create a method som prints which grade level the student are in
    // ( Elementary Class, Middle Class, Upper Class,High School)
    public String gradeLevel()
    {
        //     grade<=3)
        if (grade>=1 && grade<=3){
            return "Elementary class";
        }
        else if (grade>=4 && grade <=6 )
        {
            return " Middle class";
        }
        else if (grade>=7 && grade <=9 )
        {
            return " Upper class";
        }
        else if (grade>=10 && grade <=12 )
        {
            return " High school class";
        }
        else return "Other";

    }
    public int getGrade()
    {
        return grade;
    }
    // Method to print the name
    public String studentName()
    {
        return name;
    }

}
