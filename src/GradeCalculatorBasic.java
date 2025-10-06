//Assignment 2: Grade Calculator Basic Tasks by Leon Harb

public class GradeCalculatorBasic {
    public static void main(String[] args) {
       
    	// Modified Information with my own test values
        String studentName = "Leon Harb";
        char letterGrade = 'A';
        
        // Two more quiz scores added 
        int quizScore1 = 94;
        int quizScore2 = 93; 
        int quizScore3 = 97; 
        
        //Calculate and print the average of all quizzes
        double overallScore = ((double)(quizScore1 + quizScore2 + quizScore3)) / 3; 
        System.out.println("The overall score of " + studentName + " is " + overallScore);
        
        // One output message that includes all the information on a single line
        System.out.println("Student Name: " + studentName + ", Quiz Scores: " + quizScore1 + ", "
        		+ quizScore2 + ", " + quizScore3 + ", Overall Score: " + overallScore + ", Letter Grade: "
        		+ letterGrade);
      
    }
}