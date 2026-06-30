import java.util.Scanner;

public class loopminusone {
    public static void main(String[]args){

        Scanner sc = new Scanner(System.in);

int abc = 0;
System.out.println("Enter a number2");

while (true){
int input = sc.nextInt();


    if (input == -1) {
    break;

    
}
abc += input;


}
System.out.println("con_sum:" + abc);




    }
}
