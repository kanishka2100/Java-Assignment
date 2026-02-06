import java.util.Scanner;
public class q2 {

    public static void main(String []args){
        Scanner sc= new Scanner(System.in);
        double basicSalary= sc.nextDouble();
        double Hra,Da,Pf;

        if(basicSalary >= 30000){
            Hra= 0.2*basicSalary;
            Da= 0.15*basicSalary;
        }else{
            Hra= 0.1*basicSalary;
            Da= 0.08*basicSalary;
        }
        Pf= 0.12*basicSalary;
        double netSalary= basicSalary + Hra + Da - Pf;

        
        System.out.println("net salary =" + netSalary);
    }
}
