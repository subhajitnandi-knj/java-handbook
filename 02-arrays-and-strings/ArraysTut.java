import java.util.Random;

class ArraysTut {

    public static void main(String[] args) {

        // Array example
        int [] numArr = new int[5]; // Example array of size 5
        // Initialize array elements
        for (int i = 0; i < numArr.length; i++) {
            numArr[i] = new Random().nextInt(10);
        }

        // Print array elements
        for (int i = 0; i < numArr.length; i++) {
            System.out.println("Element at index " + i + ": " + numArr[i]);
        }

        // Enhanced for loop example
        for (int n : numArr) {
            System.out.println("Element value: " + n);
        }

        // 2D array example

        int [][] matrix = new int[3][3]; // Example 2D array of size 3x3
        // Initialize 2D array elements
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = new Random().nextInt(10);
            }
        }

        // Print 2D array elements
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // Enhanced for loop for 2D array
        for (int [] row : matrix) {
            for (int n : row) {
                System.out.print(n + " ");
            }
            System.out.println();
        }

        // Jagged array example
        int [][] jaggedArray = new int[3][];
        jaggedArray[0] = new int[2];
        jaggedArray[1] = new int[3];
        jaggedArray[2] = new int[4];

        // Initialize jagged array elements
        for (int i = 0; i < jaggedArray.length; i++) {
            for (int j = 0; j < jaggedArray[i].length; j++) {
                jaggedArray[i][j] = new Random().nextInt(10);
            }
        }

        // Print jagged array elements
        for (int i = 0; i < jaggedArray.length; i++) {
            for (int j = 0; j < jaggedArray[i].length; j++) {
                System.out.print(jaggedArray[i][j] + " ");
            }
            System.out.println();
        }

        // Matrix-Addition example
        System.out.println("Matrix Addition Example:------");
        int [][] matrixA = new int[3][3];
        int [][] matrixB = new int[3][3];
        int [][] sumMatrix = new int[3][3];

        // Initialize matrixA and matrixB
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matrixA[i][j] = new Random().nextInt(10);
                matrixB[i][j] = new Random().nextInt(10);
            }
        }

        // Print matrixA and matrixB
        System.out.println("Matrix A:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matrixA[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Matrix B:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matrixB[i][j] + " ");
            }
            System.out.println();
        }

        // Perform matrix addition
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                sumMatrix[i][j] = matrixA[i][j] + matrixB[i][j];
            }
        }

        // Print sumMatrix
        System.out.println("Sum of matrixA and matrixB:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(sumMatrix[i][j] + " ");
            }
            System.out.println();
        }


        
    }
    
}
