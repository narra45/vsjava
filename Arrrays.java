import java.util.Arrays;

public class Arrrays {
    public static void main(String[] args) {

        // 1d arry
        int[] arr1 = new int[5];
        arr1[0] = 10;
        arr1[1] = 20;
        arr1[2] = 30;
        arr1[3] = 40;
        arr1[4] = 50;

        int[] arr2 = { 5, 3, 9, 1, 7 };

        // Accessing elements
        System.out.println("First element: " + arr2[0]);

        // Using for loop
        System.out.println("Using for loop:");
        for (int i = 0; i < arr2.length; i++) {
            System.out.println(arr2[i]);
        }

        // Using for-each loop
        System.out.println("Using for-each loop:");
        for (int x : arr2) {
            System.out.println(x);
        }

        // 2D Array

        int[][] matrix = {
                { 1, 2, 3 },
                { 4, 5, 6 }
        };

        System.out.println("2D Array elements:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // Arrays.toString()

        int[] arr12 = { 1, 2, 3 };
        System.out.println(Arrays.toString(arr12)); // [1, 2, 3]

        // Arrays.sort() -
        int[] arr = { 5, 2, 8, 1 };

        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr)); // [1, 2, 5, 8]

        // Arrays.asList()

        String[] arr4 = { "Java", "Python" };
        System.out.println(Arrays.asList(arr4)); // [Java, Python]

    }
}
