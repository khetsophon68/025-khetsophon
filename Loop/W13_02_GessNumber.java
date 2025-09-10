
import java.util.Random;
import java.util.Scanner;


public class W13_02_GessNumber {
    public static void main(String[] args) {
        System.out.println("Enter you guess (1-10):");
        Random rand = new Random();
        int answer = rand.nextInt(10)+1;
        Scanner kb = new Scanner(System.in);
        
        //int coutGuess = 0;
        boolean win = false;

    
        while ( coutGuess <3) {
            f
            System.out.println("Enter you guess number [1-10]= ");
            int guess = kb.nextInt();
        if (answer == guess) {
            System.out.println("Correct! You've guessed the number.");
            System.out.println("==============You Win==============");
            win = true;
            break;
        }else{
            System.out.println("Incorrect. Try again");
            System.out.println("==============You Lose==============");
        }
        coutGuess++;    
    }
    if(win == false )
    System.out.println("Game over. The correct number Was:"+ answer);
    kb.close();
    }
}
