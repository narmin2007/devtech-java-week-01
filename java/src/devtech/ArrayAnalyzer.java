package devtech;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ArrayAnalyzer {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Listdeki ededlerin sayini daxil edin: ");
        int count = scanner.nextInt();

        System.out.println("ededleri daxil edin!");
        for (int i = 0; i < count; i++) {
            int number = scanner.nextInt();
            numbers.add(number);
        }

        if (numbers.isEmpty()) {
            System.out.println("List bosdur!");
        } else {
            System.out.println("En boyuk eded: " + maximum(numbers));
        }
        System.out.println("En kicik eded: " + minimum(numbers));
        System.out.println("Ededlerin ededi ortasi: " + average(numbers));

    }

    public static int maximum(List<Integer> numbers) {
        int max = numbers.get(0);
        for (int i = 0; i < numbers.size(); i++) {
            if (numbers.get(i) > max)
                max = numbers.get(i);
        }
        return max;
    }

    public static int minimum(List<Integer> numbers) {
        int min = numbers.get(0);
        for (int i = 0; i < numbers.size(); i++) {
            if (numbers.get(i) < min)
                min = numbers.get(i);
        }
        return min;
    }

    public static double average(List<Integer> numbers) {
        double sum = 0;
        for (int i = 0; i < numbers.size(); i++) {
            sum += numbers.get(i);
        }
        return sum / numbers.size();
    }

}
