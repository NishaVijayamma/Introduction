package exercise3;
//Main method to print
public class StudentMain {
    public static void main(String[] args) {
        // Create object for class Student
        Student myStudent =new Student("Nisha",0);
        System.out.println("  Student grade "+ myStudent.getGrade());
        // Level up the grade
        myStudent.promote();
        // Print grade and grade level
        System.out.println("  Student grade "+ myStudent.getGrade());
        System.out.println( " Garde level"+myStudent.gradeLevel());
    }



}
