public class dicount {
    public static void main(String[]args){
        double amount = 9020000;
        double Discount; 
      
              

if (amount > 2000) {
    Discount = amount * 0.2;
    


}
else if (amount > 1000) {
        Discount = amount * 0.1;



    
}
else {

        Discount = 0;



}
System.out.println("amount:" + amount);
System.out.println("Discount:" + Discount);
System.out.println("payable:" + (amount - Discount));












    }
    
}
