import java.util.Arrays;

public class Arraydatatypes {
    public static void main(

            String[] args) {
        int[] marks = new int[5];
        System.out.println("Default " + marks[0]);
        marks[0] = 50;
        marks[1] = 80;
        marks[2] = 54;
        marks[3] = 60;
        marks[4] = 2;
        System.out.println(Arrays.toString(marks));
        for (int i = 0; i < marks.length; i++) {
            System.out.println(i + "=" + marks[i]);
        }

        for (int i : marks) {
            System.out.println(i);
        }
        System.out.println(marks.length);


   
            

            int max = marks[0];
int min = marks[0];

for (int i : marks) {
    if (i > max) {
        max = i;
    }
    else if (i < min) {
        min = i;
    }
}

System.out.println("Max: " + max);
System.out.println("Min: " + min);

            int maxx = marks[0];
int minn = marks[0];

 for (int i = 0; i < marks.length; i++) {
           
            
    if (marks[i] > maxx) {
        maxx = marks[i];
    }
    else if (marks[i] < minn) {
        minn = marks[i];
    }
}
System.out.println("Max: " + maxx);
System.out.println("Min: " + minn);



        }

    

}
