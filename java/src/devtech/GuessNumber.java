package devtech;

import java.util.Random;
import java.util.Scanner;

public class GuessNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int number = random.nextInt(1, 101);

        System.out.println("Eded daxil edin");

        int guess = scanner.nextInt();

        while(true){
            if(guess > number) System.out.println("Daha kicik");
            else if(guess < number) System.out.println("Daha boyuk");
            else {
                System.out.println("tebrikler, duzgun texmin etdiniz!");
                break;
            }
            guess = scanner.nextInt();
        }
    }
}
