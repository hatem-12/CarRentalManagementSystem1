package Classes;

public class Car {
    private int id;
    private String brand;
    private String model;
    private int year;
    private double pricePerDay;
    private boolean available;
    private static int carCount = 0;
    private static final double taxRate = 0.14;

    public Car(int id, String brand, String model, int year, double pricePerDay) {
        this.id = id;
        this.brand = brand.trim();
        this.model = model.trim();
        this.year = year;
        setPricePerDay(pricePerDay);
        setAvailable(true);
        ++carCount;
    }

    public Car(int id, String brand, String model, int year, double pricePerDay, boolean available) {
        this(id, brand, model, year,pricePerDay);
        setAvailable(available);

    }

    public void setPricePerDay(double pricePerDay) {
        if(pricePerDay>0){
            this.pricePerDay = pricePerDay;
        }
        else{
            this.pricePerDay=100;
        }
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public int getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public boolean isAvailable() {
        return available;
    }

    public static int getCarCount() {
        return carCount;
    }
public double getTaxRate(){
        return taxRate;
}
    public boolean searchCar(int id) {
        if (this.id == id) {
            return true;
        }
        return false;
    }
    public boolean isLuxury(){
        return false;
    }
    public double totalCost(int numDays){
        return ((this.pricePerDay*numDays)+(pricePerDay*numDays*taxRate));
    }
    public void printCar() {
        System.out.println("Car Id: " + getId());
        System.out.println("Car brand: " + getBrand());
        System.out.println("Car Model: " + getModel());
        System.out.println("Car year: " + getYear());
        System.out.println("Car price per day: " + getPricePerDay());
        if (isAvailable())

            System.out.println("Car available: Available");
        else {
            System.out.println("Car available: Not available");
        }
        System.out.println("Car tax: " + taxRate);
    }

}
