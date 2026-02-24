package exo_2;

public class Car {

    public String brand;
    public int price;
    public String model;
    public float distance;

    public Car(String brand, int price, String model, float distance) {
        this.brand = brand;
        this.price = price;
        this.model = model;
        this.distance = distance;
    }

    public void drive(float drive) {
        this.distance += drive;
    }

    public String toString() {
        return  this.brand + " - " + this.model + " - " +
                this.price + "€ - " + this.distance + "km";
    }
}
