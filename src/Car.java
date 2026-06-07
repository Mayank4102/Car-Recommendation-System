public class Car {
    String brand;
    String model;
    String type;
    String transmission;
    String fuelType;
    double mileage;
    double price;
    double power;

    public Car(String inputBrand, String inputModel, String inputType, String inputTransmission,
               String inputFuelType, double inputMileage, double inputPrice, double inputPower){
        this.brand = inputBrand;
        this.model = inputModel;
        this.type = inputType;
        this.transmission = inputTransmission;
        this.fuelType = inputFuelType;
        this.mileage = inputMileage;
        this.price = inputPrice;
        this.power = inputPower;
    }

    @Override
    public String toString() {
        return "Brand: " + brand +
                ", Model: " + model +
                ", Type: " + type +
                ", Transmission: " + transmission +
                ", Fuel Type: " + fuelType +
                ", Mileage: " + mileage +
                ", Price: " + price +
                ", Power: " + power;
    }
}

