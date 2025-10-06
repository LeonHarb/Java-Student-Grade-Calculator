//Assignment #2: Grade Calculator Advanced Tasks by Leon Harb

import java.util.Scanner;  
import java.text.DecimalFormat; 

public class GradeCalculatorAdvanced {
   
	public static void main(String[] args) {
		
		System.out.println("Student Grade Summary\n-------------------");
		
		DecimalFormat df = new DecimalFormat("0.00");
		Scanner input = new Scanner(System.in);
		
        // Get Student's Name
		System.out.print("Enter your first name: ");
		String studentFirstName = input.nextLine();
		System.out.print("Enter your last name: ");
        String studentLastName = input.nextLine();
        System.out.print("Enter your middle initial (If not applicable press enter): ");
        String middleInitial = input.nextLine();
        
        
        // Get Quiz Scores & calculate Average Quiz Score
        System.out.print("Enter the your score for Quiz #1: ");
        int quizScore1 = input.nextInt();
        System.out.print("Enter the your score for Quiz #2: ");
        int quizScore2 = input.nextInt();
        System.out.print("Enter the your score for Quiz #3: ");
        int quizScore3 = input.nextInt();
        
        double averageQuizScore = (quizScore1 + quizScore2 + quizScore3) / 3;
       
        // Participation
        System.out.print("Enter your participation score: "); 
        double participation = input.nextDouble();
     
        // Attendance
        System.out.print("Enter the total number of days of this school year: ");
        int totalDays = input.nextInt();
        System.out.print("Enter the number of days you attended class: ");
        int numDaysAttended = input.nextInt();
      
        boolean name = isNameEmpty(studentFirstName, studentLastName, middleInitial);
        errorName(name, studentFirstName, studentLastName, middleInitial);
        displayQuizScores(quizScore1, quizScore2, quizScore3);
        System.out.println("Participation: " + participation + "%");
        boolean error = errorAttendance(numDaysAttended, totalDays);
        double attendance = calculateAttendance(error, numDaysAttended, totalDays);
        
      // Weighted Average
        double weightedAverage = 0.4 * averageQuizScore + 0.2 * participation + 0.4 * attendance; 
        if(averageQuizScore >= 0 && averageQuizScore <= 100 && attendance >= 0 && participation >= 0) {
      	System.out.println("Weighted Average: " + df.format(weightedAverage));
        }
        else {
      	System.out.println("Weighted Average: The Weighted Average cannot be calculated due to previous wrong input of information");
        }
        
        getLetterGrade(weightedAverage);
        boolean passOrFail = checkStatus(weightedAverage, participation);
        displayStatus(passOrFail);
        
        input.close();
           
    }

	public static boolean isNameEmpty (String studentFirstName, String studentLastName, String middleInitial) {
		if(studentFirstName == "" && studentLastName == "" && middleInitial == "") {
			return true;
		}
		else {
			return false;
		}
	}
	
	public static void errorName (boolean name, String studentFirstName, String studentLastName, String middleInitial) {
		if(name == false) {
			 if(middleInitial == "") {
		        	System.out.println("Student Name: " + studentFirstName + " " + studentLastName);
		        }
		        else {
		        	System.out.println("Student Name: "+ studentFirstName + " " + middleInitial + ". " + studentLastName);
		        }
		}
		else {
			System.out.println("ERROR! You need to enter your name. Please try again.");
		}
	}
	
	public static void displayQuizScores(int quizScore1, int quizScore2, int quizScore3) {
		if(quizScore1 >= 0 && quizScore1 <= 100 && quizScore2 >= 0 && quizScore2 <= 100 && quizScore3 >= 0 && quizScore3 <= 100) {
			System.out.println("Quiz Scores: " + quizScore1 + "," + quizScore2 + "," + quizScore3);
		}
		else {
			System.out.println("ERROR!The three quiz scores should be between 0-100. Please try again.");
		}
	}
	public static boolean errorAttendance(int numDaysAttended, int totalDays) {
		if(numDaysAttended <= 0 || totalDays <= 0) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public static double calculateAttendance(boolean error, int numDaysAttended, int totalDays) {
		DecimalFormat df = new DecimalFormat("0.00");
		double attendance = ((double)numDaysAttended) / totalDays * 100;
		if(error == false) {
			System.out.println("Attendance: " + df.format(attendance) + "% " + "(" + numDaysAttended + "/" + totalDays + ")");
		}
		else {
			System.out.println("ERROR! The number of days you attended and/or the total number of days can't be negative. Please try again.");
		}
		return attendance;
	}
	
	public static void getLetterGrade(double weightedAverage) {
        char letterGrade;

        if(weightedAverage >= 90) {
      	letterGrade = 'A';
      	System.out.println("Letter Grade: " + letterGrade);
        }
        else if(weightedAverage >= 80) {
      	letterGrade = 'B';
      	System.out.println("Letter Grade: " + letterGrade);
        }
        else if(weightedAverage >= 70) {
      	letterGrade = 'C';
      	System.out.println("Letter Grade: " + letterGrade);
        }
        else if(weightedAverage >= 60) {
      	letterGrade = 'D';
      	System.out.println("Letter Grade: " + letterGrade);
        }
        else{
      	letterGrade = 'F';
      	System.out.println("Letter Grade: " + letterGrade);
        }
	}
	
	public static boolean checkStatus(double weightedAverage, double participation) {
		if(weightedAverage >= 70.0 && participation >= 75.0) {
			return true; 
	    }
	    else {
	    	return false; 
	    }
		
	}
	
	public static void displayStatus(boolean passOrFail) {
		if(passOrFail == true) {
	        System.out.println("Status: PASSED"); 
	    }
	    else {
	      	System.out.println("Status: FAILED"); 
	    }
	}
}