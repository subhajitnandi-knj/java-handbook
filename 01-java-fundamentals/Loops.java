public class Loops {
    public static void main(String[] args) {
        // Example of a for loop
        for (int i = 1; i <= 5; i++) {
            System.out.println("Iteration " + i);
        }

        // Example of a while loop
        int j = 1;
        while (j <= 5) {
            System.out.println("Iteration " + j);
            j++;
        }
        System.out.println("While loop finished.");
        System.out.println("value of j after while loop: " + j);

        // Example of a do-while loop
        int k = 1;
        do {
            System.out.println("Iteration " + k);
            k++;
        } while (k <= 5);
        System.out.println("Do-while loop finished.");
        System.out.println("value of k after do-while loop: " + k);

        // Example of an enhanced for loop
        int[] numbers = {1, 2, 3, 4, 5};
        for (int num : numbers) {
            System.out.println("Number: " + num);
        }

        // Example of a nested loop
        for (int m = 1; m <= 3; m++) {
            for (int n = 1; n <= 2; n++) {
                System.out.println("m: " + m + ", n: " + n);
            }
        }

    }
}
