package devtech;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("birinci ededi daxil edin");
        double num1 = scanner.nextDouble();
        scanner.nextLine();

        System.out.println("ikinci ededi daxil edin");
        double num2 = scanner.nextDouble();
        scanner.nextLine();

        String emeliyyat  = "";
        System.out.println("""
    yerine yetirmek istediyiniz emeliyyati secin:
        0 - hesablamani bitir
        1 - Toplama
        2 - Cixma
        3 - Vurma
        4 - Bolme
                """);
        emeliyyat = scanner.nextLine();

        while(!emeliyyat.equals("0")){
            switch (emeliyyat) {
                case "0":
                    System.out.println("Hesablama bitdi!");
                    break;
                case "1":
                    System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
                    break;
                case "2":
                    System.out.println(num1 + " - " + num2 + " = " + (num1 - num2));
                    break;
                case "3":
                    System.out.println(num1 + " * " + num2 + " = " + (num1 * num2));
                    break;
                case "4":
                    if(num2 == 0)
                    System.out.println("Sifira bolme yoxdur");
                    else System.out.println(num1 + " / " + num2 + " = " + (num1 / num2));
                    break;
                default:
                    break;
            }
            if(!emeliyyat.equals("0")){
                System.out.println("""
    yerine yetirmek istediyiniz emeliyyati secin:
        0 - hesablamani bitir
        1 - Toplama
        2 - Cixma
        3 - Vurma
        4 - Bolme
                """);
            
             emeliyyat = scanner.nextLine();
            }
            

        }
}
}
