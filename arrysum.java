import java.util.Arrays;

public class arrysum{
    public static void main(String[]args){

int[] arry = {25,5,6,4,7};
System.out.println(Arrays.toString(arry));
// int sum = 0;
// for(int 
//     i = 0; i < arry.length ; i++ 

   
// )
// {
//      sum +=arry[i];


// }
// System.out.println("sum " + sum);

int sum = Arrays.stream(arry).sum();
System.out.println("sum " + sum);

    }
}
