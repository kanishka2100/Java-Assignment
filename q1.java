import java.util.Scanner;
public class q1 {

    public static void main(String []args){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter price");
        double price= sc.nextDouble();
        System.out.println("enter quality");
        int quantity= sc.nextInt();
        

        double totalBill= price*quantity;
        double discountRate= 0;

        if(totalBill >= 2000){
            discountRate= 0.05;
        }else if(totalBill >= 5000){
            discountRate= 0.1;
        }
        double discountAmount= totalBill*discountRate;
        double discountedAmount= totalBill-discountAmount;
        double gstAmount= discountAmount*0.18;
        double finalPay= discountedAmount + gstAmount;

       
        System.out.println("final bill =" + finalPay);
    }
    
}
