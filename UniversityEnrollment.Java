import java.util.Scanner;

public class UniversityEnrollment{
    public static void main (String[] args){
        Scanner sc= new Scanner(System.in);
        try
        {
            System.out.print("Enter Student Name:");
            String name= sc.nextLine();
            System.out.print("Enter age:");
            int age= sc.nextInt();
            System.out.print("Enter Course ID:");
            int CourseID= sc.nextInt();
            System.out.print("Enter Credits:");
            int Credits= sc.nextInt();
if (age<17 ||age>30){
    System.out.println("Invalid Age. Must be between 17n and 30.");
}
else if(CourseID<10000 ||CourseID>99999){
    System.out.println("Invalid Course ID. Must be 5-digit number.");
}
else if(Credits<1||Credits>30){
    System.out.println("Invalid number of credits. Must be between 1 and 30.");
}else{
System.out.println("Enrollment Successful."); }
System.out.println("Student Name:"+name);
System.out.println("Age:"+age);
System.out.println("Course ID:"+CourseID);
System.out.println("Credits:"+Credits);
        }
catch(Exception e){
    System.out.println("Error:Please enter valid numeric inputs for age,Course ID, and credits.");
}
sc.close();
    }
}
