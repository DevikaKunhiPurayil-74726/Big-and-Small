import java.util.Random;

public class Main {
     static void main(String[] args) {

        Random random = new Random();

        int count = 0;


        int number = random.nextInt(100) + 1;
        int min = number;
        int max = number;


        while (count < 10) {

            number = random.nextInt(100) + 1;
            System.out.println("Generated number: " + number);


            if (number < min) {
                min = number;
            }


            if (number > max) {
                max = number;
            }

            count++;
        }

        System.out.println("Smallest number = " + min);
        System.out.println("Largest number = " + max);
    }
}