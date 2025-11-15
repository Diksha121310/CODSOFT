import java.util.Random;
import java.util.Scanner;

public class GuessNo{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        int s = 0;
        boolean p = true;
        System.out.println("Guess the number between 1 to 100");
        while(p){
            int n = r.nextInt(100)+1;
            int m = 7;
            int a = 0;
            boolean g = false;
            System.out.println("New number has been chosen, You have " + m + "chances to find it");
            while(a<m){
                System.out.println("\n Enter Your Guess");

                if(!sc.hasNextInt()){
                    System.out.println("Not Valid Number, Try Again");
                    sc.next();
                    continue;
                }
                int guess = sc.nextInt();
                a++;
                if(guess==n){
                    System.out.println("You guessed it in " + a + "attempts");
                    g = true;
                    s++;
                    break;
                }
                else if(guess>n){
                    System.out.println("Too High, Try guessing smaller number");
                }
                else{
                    System.out.println("Too Low, Try guessing bigger number");
                }
            }
            System.out.println("Attempts left:"+(m-a));
            if(!g){
                System.out.println("You ran out of tries");
                System.out.println("The secret number was " + n);
            }
            System.out.println("Your current score:"+s + "round(s) won");
            System.out.println("Would you like to play another round?(yes/no)");
            sc.nextLine();
            String response = sc.nextLine().trim().toLowerCase();
            if (response.equals("no")|| response.equals("n")){
                p = false;
                System.out.println("Thanks for playing");
            } 
            else{
                System.out.println("Let's go again");
            }
        }
        System.out.println("Game over! You won a total of " + s + "round(s)");
        sc.close();
    }
}

