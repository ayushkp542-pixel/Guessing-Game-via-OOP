import java.util.Scanner;
import java.util.Random;

public class GuessingGameOOP {
    public static void main(String[]args){
        Game g=new Game();
        boolean b=false;
        while(!b){
            g.takeUserInput();
            b=g.isCorrectNumber();
        }
    }
}

class Game{
    Scanner sc=new Scanner(System.in);
    public int CompC;
    public int userc;
    private int attempts=0;//Private to use concepts getters and setters
    public int getAttempts() {
        return attempts;
    }
    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }
    //Constructor to generate a random number initialize it while creating object only.
    Game(){
        Random num=new Random();
        CompC=num.nextInt(0,101);
    }
    //Method to take userinput 
    void takeUserInput(){
        System.out.print("Enter your Choice:");
        userc=sc.nextInt();
    }
    //Method for game logic
    boolean isCorrectNumber(){
        setAttempts(getAttempts()+1);
        if(userc==CompC){
            System.out.printf("Congo you  won in %d attempts",getAttempts());
            return true;
        }
        else if(userc>CompC){
            System.out.println("Too high");
        }
        else if(userc<CompC){
            System.out.println("Too low");
        }
        return false;
    }
}