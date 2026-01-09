
import javax.swing.*;
public class Demo{
	
    public static void main (String[] args){ // main method 
        // variable storing the contestants name
        String contestantName; 
        //keep asking for the users name until we get some input
        do{
            String display= "********\nContestant Registration\n********\n Enter you first name: ";
            contestantName= JOptionPane.showInputDialog(display); // the contestants name is being outputted
            // repeat when input is null or empty
        } while(contestantName==null || contestantName.isEmpty());
        /*This method will display a welcome message 
         *to the Master mind contestant.
         */
        JOptionPane.showMessageDialog(null, "Greetings " + contestantName + "! You have enlighted us with your registration to this Quiz");
        MasterMinds quiz = new MasterMinds();
        
        // calling for the methods in the Master Minds quiz
        quiz.quizTopic();
        quiz.displayScore(contestantName);
    }
}