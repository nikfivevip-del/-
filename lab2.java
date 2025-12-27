abstract class Vehicle {
    protected String brand;
    protected String model;
    protected int year;

    public Vehicle() {}

    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public abstract void move();

    public void showInfo() {
        System.out.println("Бренд: " + brand + ", Модель: " + model + ", Год: " + year);
    }
}

class Car extends Vehicle {
    private int seats;

    public Car() {}

    public Car(String brand, String model, int year, int seats) {
        super(brand, model, year);
        this.seats = seats;
    }

    @Override
    public void move() {
        System.out.println(brand + " " + model + " перевозит пассажиров (" + seats + " мест).");
    }

    public void openTrunk() {
        System.out.println(brand + " " + model + " открывает багажник.");
    }
}

class Truck extends Vehicle {
    private double loadCapacity;

    public Truck() {}

    public Truck(String brand, String model, int year, double loadCapacity) {
        super(brand, model, year);
        this.loadCapacity = loadCapacity;
    }

    @Override
    public void move() {
        System.out.println(brand + " " + model + " перевозит груз весом " + loadCapacity + " тонн.");
    }

    public void unload() {
        System.out.println(brand + " " + model + " разгружает товар.");
    }
}

class Motorcycle extends Vehicle {
    private int power;

    public Motorcycle() {}

    public Motorcycle(String brand, String model, int year, int power) {
        super(brand, model, year);
        this.power = power;
    }

    @Override
    public void move() {
        System.out.println(brand + " " + model + " мчится с мощностью " + power + " л.с.");
    }

    public void doWheelie() {
        System.out.println(brand + " " + model + " делает вилли.");
    }
}

public class lab2 {
    public static void main(String[] args) {
        Vehicle car = new Car("Toyota", "Camry", 2020, 5);
        Vehicle truck = new Truck("Volvo", "FH16", 2018, 20);
        Vehicle moto = new Motorcycle("Yamaha", "MT-07", 2021, 75);

        car.showInfo();
        car.move();

        truck.showInfo();
        truck.move();

        moto.showInfo();
        moto.move();
    }
}
