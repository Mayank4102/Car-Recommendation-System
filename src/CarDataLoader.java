import java.util.ArrayList;
import java.io.*;

public class CarDataLoader {
    public ArrayList<Car> loadCars(){
        ArrayList<Car> cars = new ArrayList<>();

        try{
//            File file = new File("Car_recommendation/src/cars.csv");
//            System.out.println(file.getAbsolutePath());
//            System.out.println(file.exists());
            BufferedReader br = new BufferedReader(new FileReader("Car_recommendation/src/cars.csv"));

            br.readLine();
            String line;

            while((line = br.readLine())!=null){
                String[] data = line.split(",");

                String brand = data[0];
                String model = data[1];
                String type = data[2];
                String transmission = data[3];
                String fuelType = data[4];
                double mileage = Double.parseDouble(data[5]);
                double price = Double.parseDouble(data[6]);
                double power = Double.parseDouble(data[7]);

                Car car = new Car(
                        brand, model, type, transmission, fuelType, mileage, price, power
                );
                cars.add(car);

            }
            br.close();
        }catch (IOException e){
            System.out.println("Error reading CSV file: " + e.getMessage());
        }
        return cars;
    }
}
