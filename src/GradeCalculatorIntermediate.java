//Assignment 2: Grade Calculator Intermediate Tasks by Leon Harb

import java.text.DecimalFormat;

public class GradeCalculatorIntermediate {
   
	public static void main(String[] args) {
		
		DecimalFormat df = new DecimalFormat("0.000");
		
	
		System.out.println("Student Grade Summary\n-------------------");
       
       // Student Name 
		String studentFirstName = "Leon";
        String studentLastName = "Harb"; 
        char middleInitial = 'S';
        System.out.println("Student Name: " + studentFirstName + " " + middleInitial + "." + " " + studentLastName);
        
        // Letter Grade
        char letterGrade = 'A';
        System.out.println("Letter Grade: " + letterGrade);
       
        // Quiz Scores + Average Quiz Score
        int quizScore1 = 87;
        int quizScore2 = 90;
        int quizScore3 = 100;
        double averageQuizScore = (quizScore1 + quizScore2 + quizScore3) / 3;
        System.out.println("Quiz scores: " + quizScore1 + ", " + quizScore2 + ", " + quizScore3);
        
        // Participation
        double participation = 83.555555;
        System.out.println("Participation: " + df.format(participation) + "%");
        
        // Attendance
        int totalDays = 250;
        int noDaysAttended = 158;
        double attendance = ((double)noDaysAttended / totalDays) * 100;
        System.out.println("Attendance: " + attendance + "% " + "(" + noDaysAttended + "/" + totalDays + ")");
        
        
        // Weighted Average
        double weightedAverage = (0.4 * averageQuizScore) + (0.2 * participation) + (0.4 * attendance); 
        System.out.println("Weighted Average: " + df.format(weightedAverage));
        
        // Status (Pass or Fail)
        boolean passOrFail;
        if(weightedAverage >= 70.0 && participation >= 75.0) {
        	passOrFail = true; 
        }
        else {
        	passOrFail = false; 
        }
        if(passOrFail == true) {
        	System.out.println("Status: PASSED"); 
        }
        else {
        	System.out.println("Status: FAILED"); 
        }
       
    }
}


