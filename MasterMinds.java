import java.util.Scanner;
import javax.swing.*;
public class MasterMinds{
    
    Scanner sc = new Scanner(System.in);
    // variable that stores formula 1 mark
    int formulaOneMark=0;

    // variable that stores solar system mark
    int solarSystemMark= 0;

    // variable that stores movies mark
    int moviesMark= 0;

    /*This variable will store the questions and answers of 
     *the topic Formula 1.
     */
     String[] formulaOneQuestions={
            "Complete the name of this famous F1 driver. 'Kimi____'"+
            "\n1. Piquet"+
            "\n2. Raikkonen"+
            "\n3. Lauda",
            /*-------------*/
            "Where was the first Formula 1 race held at night?"+
            "\n1. Singapore"+
            "\n2. Abu Dhabi"+
            "\n3. Monza",
            /*-------------*/
            "What number car did Yuji Ide drive in the 2006 Australian Grand Prix?"+
            "\n1. 11"+
            "\n2. 17"+
            "\n3. 23",
            /*-------------*/
            "Which Fromula 1 driver has had the most podium finishes?"+
            "\n1. Michael Schmacher"+
            "\n2. Aryton Senna"+
            "\n3. Fernando Alonso",
            /*---------------*/
            "Juan Pablo Montoya left F1 in 2006 to join?"+
            "\n1. MotoGP"+
            "\n2. NASCAR"+
            "\n3. WRC",
            /*--------------*/
            "Who won the 1998 F1 World Drivers' Championship?"+
            "\n1. Williams"+
            "\n2. Ferrari"+
            "\n3. McLaren",
            /*-------------*/
            "Where was Max Verstappen's maiden F1 victory?"+
            "\n1. Monaco GP"+
            "\n2. Austria GP"+
            "\n3. Spanish GP",
            /*-------------*/
            "When was the halo introduced in F1?"+
            "\n1. 2016"+
            "\n2. 2018"+
            "\n3. 2017",
            /*-------------*/
            "Where did Lewis Hamilton win his first F1 race?"+
            "\n1. Canada"+
            "\n2. United Kingdom"+
            "\n3. Italy",
            /*-------------*/
            "Where did Carlos Sainz win his first Grand Prix?"+
            "\n1. Monza GP"+
            "\n2. Silverstone GP"+
            "\n3. Azerbaijan GP",
            /*-------------*/
        };
        
    // This array consists the F1 topic answers 
    int[] formulaOneAnswers={
            2,1,3,1,2,3,3,2,1,2
        };
        
    /*This variable will store the questions and answers
     *of the topic Solar System.
     */
    String[] solarSystemQuestions={
            "Which planet is nearest to the earth?"+
            "\n1. Mars"+
            "\n2. Jupiter"+
            "\n3. Venus",
            /*-------------*/
            "When was the first man made object sent into space?"+
            "\n1. 1957"+
            "\n2. 1998"+
            "\n3. 1934",
            /*-------------*/
            "Which planet has approximately the same landmass as Earth?"+
            "\n1. Saturn"+
            "\n2. Mars"+
            "\n3. Earth",
            /*-------------*/
            "What is the orbital period of the Moon?"+
            "\n1. 27 days"+
            "\n2. 30 days"+
            "\n3. 25 days",
            /*-------------*/
            "Which planet is closest to the sun?"+
            "\n1. Mars"+
            "\n2. Venus"+
            "\n3. Mercury",
            /*-------------*/
            "Which planet has the most Moons?"+
            "\n1. Saturn"+
            "\n2. Jupiter"+
            "\n3. Neptune",
            /*-------------*/
            "Which is the coldest and smallest of all planets?"+
            "\n1. Mercury"+
            "\n2. Pluto"+
            "\n3. Uranus",
            /*-------------*/
            "Which planet is also known as 'red planet'?"+
            "\n1. Mars"+
            "\n2. Jupiter"+
            "\n3. Pluto",
            /*-------------*/
            "Which planet emmits green light?"+
            "\n1. Neptune"+
            "\n2. Venus"+
            "\n3. Uranus",
            /*-------------*/
            "Which of these is the largest natural satellite in the solar system?"+
            "\n1. Ganymede"+
            "\n2. Lysistrata"+
            "\n3. corstorphine",
            /*-------------*/
        };
        
    // This array consists the Solar System topic answers
    int[] solarSystemAnswers={
            3,1,2,1,3,2,2,1,3,1
        };
        
    /*This variable will store the questions and answers 
     *of the topic movies.
     */
    String[] moviesQuestions={
            "What flavor of Pop Tarts does Buddy the Elf use in his spaghetti in Elf?"+
            "\n1. Chocolate"+
            "\n2. Gummies"+
            "\n3. Strawberries",
            /*-------------*/
            "What was Scream originally called?"+
            "\n1. The lost soul"+
            "\n2. Skeletons in the house"+
            "\n3. Scary Movie",
            /*-------------*/
            "Finish the last word in this famous Toy Story quote:'To infinity and ____!"+
            "\n1. over"+
            "\n2. beyond"+
            "\n3. lightyear",
            /*-------------*/
            "How many Pixar animated films have been released?"+
            "\n1. 30"+
            "\n2. 15"+
            "\n3. 26",
            /*-------------*/
            "Which of these is not one of the seven Dwarfs:"+
            "\n1. Angry"+
            "\n2. Dopey"+
            "\n3. Doc",
            /*-------------*/
            "In Bambi, what is the name of Bambi's skunk friend?"+
            "\n1. Leaf"+
            "\n2. Flower"+
            "\n3. White",
            /*-------------*/
            "Which of these Disney movies was released first:Pocahontas, The Lion King or Mulan?"+
            "\n1. Mulan"+
            "\n2. The Lion King"+
            "\n3. Pocahontas",
            /*-------------*/
            "Including the 2018 film, how many versions of 'A Star Is Born' are there?"+
            "\n1. Six"+
            "\n2. Two"+
            "\n3. Four",
            /*-------------*/
            "In what year did Keanu Reeves make his movie debut?"+
            "\n1. 1986"+
            "\n2. 1976"+
            "\n3. 1886",
            /*-------------*/
            "Which of these characters is NOT in the 2012's 'The Avengers':Hulk, Thor or Spider-Man?"+
            "\n1. Thor"+
            "\n2. Hulk"+
            "\n3. Spider-Man",
            /*-------------*/
        };
        
    // This array consists the movies topic answers
    int[] moviesAnswers={
            1,3,2,3,1,2,2,3,1,3
        };
    // setting three falses, to check if the quiz was taken or not  
    boolean[] quizzes = {false, false, false};
    int counter = 0; // number of quizzes taken
    
    /*This method handles the questions
     *for the selected topic.
     */
    public int startQuiz( String topic, String[] questions, int[] answers ){

        int marks = 0;
        
    //temporary variable to store the contestant's topic choice 
        int choice = 0; 
        	
        System.out.println(""); // empty line
        System.out.println("******************************");
        System.out.println("Topic: " + topic); //The program displays the selected topic name
        System.out.println("******************************");

        for( int i = 0; i < 10; i++ ){

            System.out.println("Question " + (i+1) + ": " + questions[i]);

            choice = sc.nextInt();

            if( choice == 1|| choice == 2|| choice == 3){ // validating input to match possible options

                if( choice == answers[i] ){ //the program matches the user input with the topic answer array  
                    System.out.println("Correct!");
                    marks = marks + 10; //the program adds 10 marks for the correct answer
                }
                else{
                    //The program prints the correct answer if the user inputs a wrong answer
                    System.out.println("Wrong. The correct answer is " + answers[i]); 
                }

            }
            else{
                System.out.println("Invalid input. Press 1, 2 or 3");
                i = i-1;  //repeat the question until a valid input is entered
            }

            System.out.println("");
        } 

        return marks;
    }
    
    /*This method will handle the logic for 
     *choosing this quiz.
     */
    public void quizTopic(){

        int choice=0; 

        do{
            String menuChoice="*******\nEnter your quiz topic choice:\n*******\n";// prompt

            if(quizzes[0] == false){
                menuChoice+=("\n1. Formula 1");
            }

            if(quizzes[1] == false){
                menuChoice+=("\n2. The Solar System");
            }

            if(quizzes[2] == false){
                menuChoice+=("\n3. Movies");
            }
            //telling the user to input their choice and to press 0 if they want to exit 
            menuChoice+="\nInput your choice (0 to quit):"; 
            String menu=JOptionPane.showInputDialog(menuChoice); // the output of the previous line
            choice=Integer.parseInt(menu);// changing the users input to a value of type int

            switch(choice){
                case 1:{
                        formulaOneMark=startQuiz("Formula One",this.formulaOneQuestions,this.formulaOneAnswers); 
                        quizzes[0] = true;
                        counter++;
                    }
                    break;
                case 2:{
                        solarSystemMark=startQuiz("The Solar System",this.solarSystemQuestions,this.solarSystemAnswers);
                        quizzes[1]= true;
                        counter++;
                    }
                    break;
                case 3:{
                        moviesMark=startQuiz("Movies",this.moviesQuestions,this.moviesAnswers);
                        quizzes[2]= true;
                        counter++;
                    }    
                    break;
            }
      //this will repeat when the input is not equal to 0
        }  while(choice!= 0);

    } 
    // This method handles the displaying of the score
    public void displayScore(String name){
    	
        System.out.println("");
        System.out.println("******************************");
        System.out.println( name + ", thank you for completing the Quiz!");
        
        // if the counter is not equal to 0 than the results will be displayed
        if (counter != 0){  
            System.out.println("Here is your results:");
            System.out.println("******************************");
            System.out.println("******************************");
            
            // the program outputs all the marks of each topic 
            if (quizzes[0] == true) System.out.println("    Formula One: " + this.formulaOneMark);
            if(quizzes[1]==true) System.out.println("    Solar System: " + this.solarSystemMark);
            if(quizzes[2]==true) System.out.println("    Movies: " + this.moviesMark);

            System.out.println("******************************");
            
            //the program is calculating the total mark
            int totalMarks = this.formulaOneMark + this.solarSystemMark + this.moviesMark; 
            System.out.println("Your total is: " + totalMarks);
            System.out.println("******************************");
            //divide by number of topics taken
            double averageMark = (double)totalMarks/counter; 
            System.out.println("Your average mark is: " + averageMark);
            System.out.println("******************************");
        }
    }
}  