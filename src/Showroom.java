import java.util.Scanner;


public class Showroom implements utility{
     String showroom_name;
     String showroom_addrress;
     int total_employees;
     int total_cars_in_stock=0;
     String manager_name;

     public void get_details(){
         System.out.println("showroom Name :"+showroom_name);
         System.out.println("showroom adrress :"+showroom_addrress);
         System.out.println("Manager_Name :"+ manager_name);
         System.out.println("total employees :"+ total_employees);
         System.out.println("Total car in stock :"+total_cars_in_stock);

     }

     public void set_details(){
         Scanner sc = new Scanner(System.in);
         System.out.println();
         System.out.println("SHOWROOM NAME:");
         showroom_name = sc.nextLine();
         System.out.println(("SHOWROOM ADDRRESS: "));
         showroom_addrress = sc.nextLine();
         System.out.println("Manager Name:");
         manager_name = sc.nextLine();
         System.out.println("total employyes:");
         total_employees =sc.nextInt();
         System.out.println("total cars in stock:");
         total_cars_in_stock = sc.nextInt();
     }

}
