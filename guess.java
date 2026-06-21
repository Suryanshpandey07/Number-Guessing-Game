import java.util.Scanner;

public class guess {

    public static void main(String[] arr){
        int n= (int)(Math.random()*1000);
        System.out.println("guess the number between 0 and 1000");
        System.out.println("enter your guess");
        Scanner sc= new Scanner(System.in);
        int number= sc.nextInt();
        System.out.println("you have "+number+" chances to guess the number");
        boolean f=false;
        for(int i=0;i<number;i++){
            Scanner sc2= new Scanner(System.in);
            int guess= sc2.nextInt();
            if(guess==n){
                f=true;
                break;
            }
            else if(guess>n){
                System.out.println("lower\n");
            }
            else{
                System.out.println("higher\n");
            }
        }
        if(f){
            System.out.println("congratulations you guessed the number");
        }
        else{
            System.out.println("sorry you failed to guess the number, the number was "+n);
        }

    }
    
}
