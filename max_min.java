import java.util.Arrays;
import java.util.Scanner;

public class max_min {
    
    private static Object input;

    public static void main(String[] args) {
        
        int[] numbers = {2,5,6,4,5,4,8,9,5,6};
int max = numbers[0];
int min = numbers[0];
for (int num : numbers)
{
    if (num > max) {
        max = num;

        
    }
    if (num < min) {
        min = num;

        
    }

}

System.out.print(max +"   "+ min);

Scanner sc =  new Scanner(System.in) ;



String line = sc.nextLine();
String [] arry = line.split(",");
System.out.println("This Array: "  + Arrays.toString(arry));
int maxx = Integer.parseInt(arry[0].trim());
int minn = Integer.parseInt(arry[0].trim());
for(String string : arry){
    int val = Integer.parseInt(string.trim());
    if (val>maxx) {
        maxx = val;

        
    }
    if (val<minn) {
        minn = val;
        
    }
}

System.out.print("Max" + maxx);
System.out.print("min" + minn);





 Scanner scc = new Scanner(System.in);
 System.out.println();



}


    }

