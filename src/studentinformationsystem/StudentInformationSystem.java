/*Author: Nizarull Adib Khushairy bin Rosli
  Program Name: StudentInformationSystem
  Description: Program to display a student's basic information and calculate a result from two marks.
  Date: 9 December 2026
  Modified Date: 9 December 2026
  Version: 1.2.0*/

package studentinformationsystem;

public class StudentInformationSystem {

    public static void main(String[] args) {

        // Student basic information
        String studentName = "Nizarull Adib Khushairy bin Rosli";
        String studentId = "S88903";
        String programme = "Bachelor of Computer Science (Cloud Computing Security)";

        System.out.println("===== STUDENT INFORMATION SYSTEM =====");
        System.out.println("Name       : " + studentName);
        System.out.println("Student ID : " + studentId);
        System.out.println("Programme  : " + programme);

        // Two marks stored in variables
        int mark1 = 42;
        int mark2 = 39;

        // Calculate the total mark
        int totalMark = mark1 + mark2;

        System.out.println("Mark 1     : " + mark1);
        System.out.println("Mark 2     : " + mark2);
        System.out.println("Total Mark : " + totalMark);

        // Display a message based on the total mark
        if (totalMark >= 80) {
            System.out.println("Result     : Excellent");
        } else if (totalMark >= 60) {
            System.out.println("Result     : Good");
        } else {
            System.out.println("Result     : Needs Improvement");
        }
    }
}
