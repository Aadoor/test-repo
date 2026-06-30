import java.util.Arrays;

public class asc_dsc_order {

    
    public static void main(String[] args) {
        int a  [] = {5,2,5,4,8,4};
        int b = 0;
        for ( int i = 0; i<a.length; i++){
            for(int j = i+1; j < a.length; j++){

                if (a[i] > a[j]) {
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;

                    
                }
            }


        }
        for(int i : a){
            System.out.print(i + " ");


        }
        System.out.println("\n");
     

      
Bird(a, false);
arryp(a);

        



















    }

    
public static void Bird(int[] a, boolean isasc ){

    if (isasc)
        
        { for ( int i = 0; i<a.length; i++){
            for(int j = i+1; j < a.length; j++){

                if (a[i] > a[j]) {
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;  }      
                
                }
}
        
    }

    
    else { for ( int i = 0; i<a.length; i++){
            for(int j = i+1; j < a.length; j++){

                if (a[i] < a[j]) {
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;  }      
                
                }
}
        
    }



    

      

}

        public static void arryp(int[]a){

              for (int i : a){
            System.out.print(i + " ");
        }
        System.out.println("\n");

        }
// public static void Innerasc_dsc_order(

// ) {


//     for(int [] a : a2d)
//     {

//            for ( int i = 0; i<a.length; i++){
//             for(int j = i+1; j < a.length; j++){

//                 if (a[i] > a[j]) {
//                     int temp = a[i];
//                     a[i] = a[j];
//                     a[j] = temp;

                    
//                 }
//             }


        



}


    



