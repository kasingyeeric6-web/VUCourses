import java.util.Scanner;

public class VUCourses {

    public static void main(String[] args) {

        // Variable declarations
        String moduleCode;
        String courseName = "";
        int tuition = 0;

        // Scanner object for user input
        Scanner input = new Scanner(System.in);

        
        System.out.println("Enter Module Code (BSF, BIT, BCS, BCE): ");
        moduleCode = input.nextLine();

        // Convert input to uppercase to avoid case sensitivity issues
        moduleCode = moduleCode.toUpperCase();

        // Conditional statements
        if (moduleCode.equals("BSF")) {
            courseName = "BSc. Software Engineering";
            tuition = 900000;
        } 
        else if (moduleCode.equals("BIT")) {
            courseName = "BSc. Information Technology";
            tuition = 750000;
        } 
        else if (moduleCode.equals("BCS")) {
            courseName = "BSc. Computer Science";
            tuition = 800000;
        } 
        else if (moduleCode.equals("BCE")) {
            courseName = "BSc. Computer Engineering";
            tuition = 950000;
        } 
        else {
            System.out.println("Wrong Module Code details");
            return;
        }

        // Display results
        System.out.println("Course Name: " + courseName);
        System.out.println("Tuition: UGX " + tuition);
    }
}
