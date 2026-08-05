import Classes.Car;
import Classes.Customer;
import Classes.LuxuryCar;

import java.sql.SQLOutput;
import java.util.Scanner;
import java.util.logging.Level;

public class Main {
    public static boolean idValidation(Car[] cars, int id) {
        if (cars == null) {
            System.out.println("Sorry, not found cars");
            return false;
        }
        if (id <= 0) {
            System.out.println("Car not add,invalid id must be > 0");
            return false;
        }
        for (Car car : cars) {
            if (car != null) {

                if (car.getId() == id) {
                    System.out.println("Car not add,id repeated");
                    return false;
                }
            }

        }
        return true;
    }

    public static boolean idValidation(Customer[] customers, int id) {
        if (customers == null) {
            System.out.println("Sorry, not found customers");
            return false;
        }

        if (id <= 0) {
            System.out.println("Customer not add,invalid id must be > 0");
            return false;
        }
        for (Customer customer : customers) {

            if (customer != null) {
                if (customer.getId() == id) {
                    System.out.println("Customer not add,id repeated");
                    return false;
                }
            }
        }
        return true;
    }

    public static void addLuxuryCar(Scanner sc, LuxuryCar[] luxuryCars, int[] luxuryIndex) {
        if (Car.getCarCount() >= 20) {
            System.out.println("Sorry,we have maximum number of cars .");
            return;
        }
        do {
            System.out.println("Enter car:\nID\n" +
                    "Brand\n" +
                    "Model\n" +
                    "Year\n" +
                    "Price Per Day");
            boolean added = true;
            int id = sc.nextInt();
            added = idValidation(luxuryCars, id);
            sc.nextLine();
            String brand = sc.nextLine();
            String model = sc.nextLine();
            int year = sc.nextInt();
            double price = sc.nextDouble();
            double insuranceFee = sc.nextDouble();
            if (price <= 0) {
                System.out.println("car not added ,Invalid price must be positive .");
                added = false;
            }
            if (year < 1990 || year > 2026) {
                System.out.println("Year must be between 1990 and 2026.");
                added = false;
            }
            if (insuranceFee <= 0) {
                System.out.println("car not added ,Invalid insuranceFee must be positive .");
                added = false;
            }
            if (added) {
                luxuryCars[luxuryIndex[0]++] = new LuxuryCar(id, brand, model, year, price, insuranceFee);
                System.out.println("car " + id + " added.");
                break;
            }

        } while (true);

    }

    public static void addRegularCar(Scanner sc, Car[] cars, int[] regularIndex) {
        if (Car.getCarCount() >= 20) {
            System.out.println("Sorry,we have maximum number of cars .");
            return;
        }
        do {
            System.out.println("Enter car:\nID\n" +
                    "Brand\n" +
                    "Model\n" +
                    "Year\n" +
                    "Price Per Day");
            boolean added = true;
            int id = sc.nextInt();
            added = idValidation(cars, id);
            sc.nextLine();
            String brand = sc.nextLine();
            String model = sc.nextLine();
            int year = sc.nextInt();
            double price = sc.nextDouble();
            if (price <= 0) {
                System.out.println("car not added ,Invalid price must be positive .");
                added = false;
            }
            if (year < 1990 || year > 2026) {
                System.out.println("Year must be between 1990 and 2026.");
                added = false;
            }
            if (added) {
                cars[regularIndex[0]++] = new Car(id, brand, model, year, price);
                System.out.println("car " + id + " added.");
                break;
            }

        } while (true);

    }

    public static void addCustomer(Scanner sc, Customer[] customers, int[] customerIndex) {
        if (customerIndex[0] >= 20) {
            System.out.println("Sorry,Maximum limit.");
            return;
        }
        do {
            System.out.println("Enter customer:\nID\n" +
                    "Name\n" +
                    "Phone\n");
            boolean added = true;
            int id = sc.nextInt();
            added = idValidation(customers, id);
            sc.nextLine();
            String name = sc.nextLine();
            String phone = sc.nextLine();

            if (name == null || name.trim().isEmpty()) {
                System.out.println("Customer not added ,Invalid name.");
                added = false;
            }
            if (added) {
                System.out.println("Customer that id: " + id + "and his phone: " + phone + " added.");
                customers[customerIndex[0]++] = new Customer(id, name, phone);
                break;
            }
        } while (true);
    }

    public static void displayAvailableCars(Car[] cars, LuxuryCar[] luxuryCars) {
        if (Car.getCarCount() == 0) {
            System.out.println("Not found cars to search");
            return;
        }
        int count = 0;
        boolean notfound = true;
        for (Car car : cars) {
            if (car != null) {
                if (car.isAvailable()) {
                    car.printCar();
                    notfound = false;
                    ++count;
                }
            }
        }
        for (LuxuryCar luxuryCar : luxuryCars) {
            if (luxuryCar != null) {
                if (luxuryCar.isAvailable()) {
                    luxuryCar.printCar();
                    notfound = false;
                    ++count;
                }
            }
        }
        if (notfound) {
            System.out.println("no car available");
            return;
        }
        System.out.println("The num of cars available is: " + count);
    }

    public static void rentCar(Scanner sc, Car[] cars, Customer[] customers, LuxuryCar[] luxuryCars, double[] totalIncome) {
        if (Car.getCarCount() == 0) {
            System.out.println("Not found cars to search");
            return;
        }
        System.out.println("Enter Customer ID\n" +
                "Car ID\n" +
                "Number of Days\n");
        int custId = sc.nextInt();
        int carId = sc.nextInt();
        int numDays = sc.nextInt();
        boolean custFound = false;
        boolean carFound = false;
        byte indexCust = -1;
        if (numDays <= 0) {
            System.out.println("Sorry, invalid days.");
            return;
        }
        if (custId > 0) {
            for (byte x = 0; x < Customer.getCount(); ++x) {
                if (customers[x].searchCustomer(custId)) {
                    if (customers[x].getRentedCarId() != -1) {
                        System.out.println("Sorry this customer has car.");
                        return;
                    }
                    indexCust = x;
                    custFound = true;
                    break;
                }
            }
            if (!custFound) {
                System.out.println("Sorry,not found customer");
                return;
            }
        }
        if (carId > 0) {
            for (Car car : cars) {
                if (car != null) {
                    if (car.searchCar(carId)) {
                        carFound = true;
                        if (car.isAvailable()) {
                            double totalcost = car.totalCost(numDays);
                            customers[indexCust].setTotalPaid(totalcost);
                            totalIncome[0] += totalcost;
                            car.setAvailable(false);
                            customers[indexCust].setRentedCarId(car.getId());
                            customers[indexCust].setRentedDays(numDays);
                            System.out.println("Rented successfully.");
                            System.out.println("Customer name: " + customers[indexCust].getName());
                            System.out.println("car brand: " + car.getBrand());
                            System.out.println("car model: " + car.getModel());
                            System.out.println("Rented days: " + numDays);
                            System.out.println("Total cost: " + totalcost);
                            break;
                        } else {
                            System.out.println("Sorry this car rented.");
                            return;
                        }
                    }
                }
            }
            for (LuxuryCar luxuryCar : luxuryCars) {
                if (luxuryCar != null) {
                    if (luxuryCar.searchCar(carId)) {
                        carFound = true;
                        if (luxuryCar.getMinimumRentalDays() > numDays) {
                            System.out.println("Sorry,luxury car rented days must >= 3.");
                            break;
                        }
                        if (!luxuryCar.isAvailable()) {
                            System.out.println("Sorry this car rented.");
                            return;
                        }
                        double totalcost = luxuryCar.totalCost(numDays);
                        customers[indexCust].setTotalPaid(totalcost);
                        totalIncome[0] += totalcost;
                        luxuryCar.setAvailable(false);
                        customers[indexCust].setRentedCarId(luxuryCar.getId());
                        customers[indexCust].setRentedDays(numDays);
                        System.out.println("Rented successfully.");
                        System.out.println("Customer name: " + customers[indexCust].getName());
                        System.out.println("car brand: " + luxuryCar.getBrand());
                        System.out.println("car model: " + luxuryCar.getModel());
                        System.out.println("Rented days: " + numDays);
                        System.out.println("Total cost: " + totalcost);
                        break;
                    }
                }
            }
            if (!carFound) {
                System.out.println("Sorry, not found car.");
                return;
            }
        }

    }

    public static void returnCar(Scanner sc, Car[] cars, Customer[] customers, LuxuryCar[] luxuryCars) {
        if (Car.getCarCount() == 0) {
            System.out.println("Not found cars to search");
            return;
        }
        System.out.println("Enter Customer ID\n");
        int custId = sc.nextInt();
        byte indexCust = -1;
        boolean custFound = false;
        if (custId > 0) {
            for (byte x = 0; x < Customer.getCount(); ++x) {
                if (customers[x].searchCustomer(custId)) {
                    indexCust = x;
                    custFound = true;
                    if (customers[x].getRentedCarId() == -1) {
                        System.out.println("Not have any car.");
                    } else {
                        for (Car car : cars) {
                            if (car != null) {
                                if (car.searchCar(customers[x].getRentedCarId())) {
                                    car.setAvailable(true);
                                    customers[x].setRentedCarId(-1);
                                    customers[x].setRentedDays(0);
                                    System.out.println(car.getBrand() + " " + car.getModel() + "returned successfully.");
                                    return;
                                }
                            }
                        }
                        for (LuxuryCar luxuryCar : luxuryCars) {
                            if (luxuryCar != null) {
                                if (luxuryCar.searchCar(customers[x].getRentedCarId())) {
                                    luxuryCar.setAvailable(true);
                                    customers[x].setRentedCarId(-1);
                                    customers[x].setRentedDays(0);
                                    System.out.println(luxuryCar.getBrand() + " " + luxuryCar.getModel() + "returned successfully.");

                                    return;
                                }
                            }
                        }
                    }
                    break;
                }
            }
            if (!custFound) {
                System.out.println("Sorry,not found customer");
                return;
            }
        }
    }

    public static void searchCarById(Scanner sc, Car[] cars, LuxuryCar[] luxuryCars) {
        if (Car.getCarCount() == 0) {
            System.out.println("Not found cars to search");
            return;
        }
        System.out.println("Enter car id to search: ");
        int id = sc.nextInt();
        for (Car car : cars) {
            if (car != null) {

                if (car.searchCar(id)) {
                    car.printCar();
                    return;
                }
            }
        }
        for (LuxuryCar luxuryCar : luxuryCars) {
            if (luxuryCar != null) {
                if (luxuryCar.searchCar(id)) {
                    luxuryCar.printCar();
                    return;
                }
            }
        }
        System.out.println("Car Not found.");
    }

    public static void displayAllCustomers(Customer[] customers, Car[] cars, LuxuryCar[] luxuryCars) {
        if (Customer.getCount() == 0) {
            System.out.println("No customers found.");
            return;
        }
        for (Customer customer : customers) {
            if (customer != null) {
                customer.printCustomerInfo();
                if (customer.getRentedCarId() == -1) {
                    System.out.println("None cars");
                    continue;
                } else {
                    for (Car car : cars) {
                        if (car != null) {
                            if (car.searchCar(customer.getRentedCarId())) {
                                car.printCar();
                                System.out.println();

                            }
                        }
                    }
                    for (LuxuryCar luxuryCar : luxuryCars) {
                        if (luxuryCar != null) {

                            if (luxuryCar.searchCar(customer.getRentedCarId())) {
                                luxuryCar.printCar();
                                System.out.println();

                            }
                        }
                    }
                }
            }
        }
    }

    public static void showMenu() {

        System.out.println("\t\t\tMenu\n" +
                "========================================\n" +
                "SPEEDWAY RENTALS SYSTEM\n" +
                "========================================\n" +
                "1. Add Regular Car\n" +
                "2. Add Luxury Car\n" +
                "3. Add Customer\n" +
                "4. Display All Cars\n" +
                "5. Display Available Cars\n" +
                "6. Rent a Car\n" +
                "7. Return a Car\n" +
                "8. Search Car by ID\n" +
                "9. Search Car by Brand\n" +
                "10. Display All Customers\n" +
                "0. Exit\n" +
                "========================================\n" +
                "Enter your choice:");
    }

    public static void displayAllCars(Car[] cars, LuxuryCar[] luxuryCars) {
        if (Car.getCarCount() == 0) {
            System.out.println("Not found cars to search");
            return;
        }

        for (Car car : cars) {
            if (car != null) {
                car.printCar();
                System.out.println();
            }
        }
        for (LuxuryCar luxuryCar : luxuryCars) {
            if (luxuryCar != null) {
                luxuryCar.printCar();
                System.out.println();
            }
        }
    }

    public static void searchCarByBrand(Scanner sc, Car[] cars, LuxuryCar[] luxuryCars) {
        if (Car.getCarCount() == 0) {
            System.out.println("Not found cars to search");
            return;
        }
        System.out.println("Enter car brand to search: ");
        sc.nextLine();
        String brand = sc.nextLine();
        boolean notfound = true;
        for (Car car : cars) {
            if (car != null) {
                if (car.getBrand().equals(brand)) {
                    car.printCar();
                    System.out.println();
                    notfound = false;
                }
            }
        }
        for (LuxuryCar luxuryCar : luxuryCars) {
            if (luxuryCar != null) {
                if (luxuryCar.getBrand().equals(brand)) {
                    luxuryCar.printCar();
                    System.out.println();
                    notfound = false;
                }
            }
        }
        if (notfound) {
            System.out.println("Car Not found.");
        }

    }

    public static void displayStastics(double[] totalIncome, Car[] cars, LuxuryCar[] luxuryCars) {

        int countRentedCars = 0;
        double averagePrices = 0;
        double maxPrice = 0;
        Car mostCar = null;
        if (Car.getCarCount() != 0) {
            for (Car car : cars) {
                if (car != null) {
                    if (!car.isAvailable()) {
                        ++countRentedCars;
                    }
                    if (car.getPricePerDay() >= maxPrice) {
                        mostCar = car;
                        maxPrice = car.getPricePerDay();
                    }
                    averagePrices += car.getPricePerDay();
                }
            }
            for (LuxuryCar luxuryCar : luxuryCars) {
                if (luxuryCar != null) {
                    if (!luxuryCar.isAvailable()) {
                        ++countRentedCars;
                    }
                    if (luxuryCar.getPricePerDay() >= maxPrice) {
                        mostCar = luxuryCar;
                        maxPrice = luxuryCar.getPricePerDay();
                    }
                    averagePrices += luxuryCar.getPricePerDay();
                }
            }
            averagePrices /= Car.getCarCount();
        }
        System.out.println("========== Office Statistics ==========\n" +
                "Total Income        : " + totalIncome[0] + "\n" +
                "Rented Cars         : " + countRentedCars + "\n" +
                "Average Daily Price : " + averagePrices + "\n");
        if (Car.getCarCount() > 0) {
            System.out.println("Most Expensive Car  : \n");
            mostCar.printCar();
        } else {
            System.out.println("Most Expensive Car: No cars Exist\n");
        }
        System.out.println("=======================================");
    }

    public static void speedWayRentalsSystem() {
        Scanner sc = new Scanner(System.in);
        Car[] cars = new Car[20];
        Customer[] customers = new Customer[20];
        LuxuryCar[] luxuryCars = new LuxuryCar[20];
        int[] regularIndx = {0};
        int[] luxuryIndex = {0};
        int[] customerIndex = {0};
        double[] totalIncome = new double[1];
        totalIncome[0] = 0;
        boolean flag = true;
        do {
            showMenu();
            byte operationChoice = sc.nextByte();
            switch (operationChoice) {
                case 0:
                    System.out.println("Thank you for using SpeedWay Rentals System");
                    displayStastics(totalIncome, cars, luxuryCars);
                    flag = false;
                    break;
                case 1:
                    addRegularCar(sc, cars, regularIndx);
                    break;
                case 2:
                    addLuxuryCar(sc, luxuryCars, luxuryIndex);
                    break;
                case 3:
                    addCustomer(sc, customers, customerIndex);
                    break;
                case 4:
                    displayAllCars(cars, luxuryCars);
                    break;
                case 5:
                    displayAvailableCars(cars, luxuryCars);
                    break;
                case 6:
                    rentCar(sc, cars, customers, luxuryCars, totalIncome);
                    break;
                case 7:
                    returnCar(sc, cars, customers, luxuryCars);
                    break;
                case 8:
                    searchCarById(sc, cars, luxuryCars);
                    break;
                case 9:
                    searchCarByBrand(sc, cars, luxuryCars);
                    break;
                case 10:
                    displayAllCustomers(customers, cars, luxuryCars);
                    break;
                case 11:
                    displayStastics(totalIncome, cars, luxuryCars);
                    break;
                default:
                    System.out.println("Invalid choice,try again");
            }
        } while (flag);
    }

    public static void main(String[] args) {
        speedWayRentalsSystem();
    }
}