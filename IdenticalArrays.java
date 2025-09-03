/*Jeff Weimer
 * Module 1 Programming Assignment (3) 
 * 9/2/25
 */

import java.util.Scanner;

public class IdenticalArrays {
    
    public static boolean equals(int[][] m1, int[][] m2) {
        
        if (m1.length != m2.length) {
            return false;
        }
        
        for (int i = 0; i < m1.length; i++) {
    
            if (m1[i].length != m2[i].length) {
                return false;
            }
            
            for (int j = 0; j < m1[i].length; j++) {
                if (m1[i][j] != m2[i][j]) {
                    return false;
                }
            }
        }
        
        return true;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
    
        int[][] array1 = new int[3][3];
        int[][] array2 = new int[3][3];
        
     // first array
        System.out.print("Enter list1: ");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                array1[i][j] = scanner.nextInt();
            }
        }
        scanner.nextLine();
        
    // second array
        System.out.print("Enter list2: ");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                array2[i][j] = scanner.nextInt();
            }
        }
        
    // check if identical
        if (equals(array1, array2)) {
            System.out.println("The two arrays are identical");
        } else {
            System.out.println("The two arrays are not identical");
        }
        
        scanner.close();
    }
}