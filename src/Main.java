import java.util.ArrayList;
import java.io.*;
public class Main {
    public static void main(String[] args) {

        System.out.println("Hello world!");
//        System.out.println(System.getProperty("user.dir"));

        CarDataLoader loader = new CarDataLoader();

        ArrayList<Car> cars = loader.loadCars();
        System.out.println("Cars loaded:" + cars.size());

        for(Car car: cars){
            System.out.println(car);
        }
    }
}