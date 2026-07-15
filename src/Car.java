//import java.sql.SQLOutput;
import java.util.Scanner;

public class Car extends Showroom  implements utility{

    String car_name;
    String car_color;
    String car_fuel_type;
    int car_price;
    String car_type;
    String car_transmission;

    @Override
    public void get_details() {
        System.out.println("NAME :"+ car_name);
        System.out.println("COLOUR:"+ car_color);
        System.out.println(" fuel type :"+ car_fuel_type);
        System.out.println("car price :"+ car_price);
        System.out.println("Car type :" + car_type);
        System.out.println("car transmission:"+car_transmission);
    }

    @Override
    public void set_details() {
        Scanner sc =new  Scanner (System.in);
        System.out.println("===================== +++ ENTER YOUR NAME ++++ ==============");
        System.out.println();
        System.out.println("CAR NAME: ");
        car_name = sc.nextLine();
        System.out.print(("CAR COLOR: "));
        car_color = sc.nextLine();
        System.out.print("CAR FUEL TYPE(PETROL/DIESEL): ");
        car_fuel_type = sc.nextLine();
        System.out.print("CAR PRICE: ");
        car_price = sc.nextInt();
        sc.nextLine();
        System.out.print("CAR TYPE(SEDAN/SUV/HATCHBACK): ");
        car_type = sc.nextLine();
        System.out.print("TRANSMISSION TYPE(AUTOMATIC/MANUAL): ");
        car_transmission = sc.nextLine();
        total_cars_in_stock++;
    }
}
