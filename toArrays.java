import java.util.Arrays;
import java.util.Collections;

public class toArrays {

    public static void main(String[]args){

        int[] sortarray = {40, 10, 70, 20, 30, 100, 1, 15};

            Arrays.sort(sortarray);

            System.out.println(Arrays.toString(sortarray));

            Integer[] arr = {5, 2, 9, 1, 3};
            Arrays.sort(arr, Collections.reverseOrder());
            System.out.println((Arrays.toString(arr)));

            // area of sorting

            Arrays.sort(arr, 1,4);
            System.out.println(Arrays.toString(arr));

            String[] names = {"Ali", "Sadia", "Mohammad", "Rakib", "Kamal", "Mamun"};

            Arrays.sort(names);
            System.out.println(Arrays.toString(names));         

        // Array.sort(names,(a,b)->a.length() - b.length());
        // System.out.println()

        int[] abc = {5,2,5,8,7,9};
        int[] lmn = Arrays.copyOf(abc,abc.length );
        abc[0] = 100;
        lmn[1] = 200;

        System.out.println("abc"  +  Arrays.toString(abc));
        System.out.println("lmn"  +  Arrays.toString(lmn));


       

        int[] revers = {1, 2, 3, 4, 5, 6};

for (int i = revers.length - 1; i >= 0; i--) {
    System.out.print(revers[i]);
}




int[][] matrix = {
    {1,2,3,4},
    {2,3,5,6,8},

    {5,6,4,7,8,4},
    {5,4,9,4,45,5,4}
};
System.out.println("20 Array");
for (int row = 0; row < matrix.length; row++){
    for(int col = 0;col < matrix[row].length; col++){
        System.out.print(matrix[row][col] + " ");

    }
    System.out.println();
}
System.out.println("Multi");
for (int[] jio : matrix) {
    for (int meaw : jio) {
        System.out.print(meaw + " ");

        
    }
    System.out.println();
}
System.out.println(Arrays.deepToString(matrix));
    





    }
}
