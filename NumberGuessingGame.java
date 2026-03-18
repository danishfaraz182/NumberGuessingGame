import  java.util.Random;
import java.util.Scanner;

public  class NumberGuessingGame{
    public  static  void  main (String[] args){

        Scanner sc=new  Scanner(System.in);

        Random ran=new Random();

        int number =ran.nextInt(100)+1;

        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I have selected a number between 1 and 100. Can you guess it?");
        
        

int count=0;

       while(count<3){
        
        System.out.println("enter your guess: ");
        int guess = sc.nextInt();
        
        count++;

        if(guess==number){
            System.out.println("you have guessed it right ! ");
        }
        else{
            System.out.println("Wrong guess! Try again.!");

        }
       }
       System.err.println("The correct number was: " + number);


    }
}
