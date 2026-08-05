package Classes;

import java.security.SecureRandom;

public class Customer {
    private int id;
    private String name;
    private String phone;
    private int rentedCarId;
    private int rentedDays;
    private double totalPaid;
    private static int count = 0;

    public static void setCount(int count) {
        Customer.count = count;
    }

    public Customer(int id, String name, String phone) {
        setId(id);
        setName(name);
        setPhone(phone);
        setRentedCarId(-1);
        setRentedDays(0);
        setTotalPaid(0);
        ++count;
    }

    public Customer(int id, String name, String phone, int rentedCarId, int rentedDays, double totalPaid) {
        this(id, name, phone);
        setRentedCarId(rentedCarId);
        setRentedDays(rentedDays);
        setTotalPaid(totalPaid);

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name.trim();
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getRentedCarId() {
        return rentedCarId;


    }

    public void setRentedCarId(int rentedCarId) {
            this.rentedCarId = rentedCarId;

    }

    public int getRentedDays() {
        return rentedDays;
    }

    public void setRentedDays(int rentedDays) {
        if (rentedDays > 0) {
            this.rentedDays = rentedDays;
        } else {
            this.rentedDays = 0;
        }
    }

    public double getTotalPaid() {
        return totalPaid;
    }

    public void setTotalPaid(double totalPaid) {
        this.totalPaid += totalPaid;
    }

    public static int getCount() {
        return count;
    }

    public boolean searchCustomer(int id) {
        if (this.id == id) {
            return true;
        }
        return false;
    }
public boolean hasRentedCar(){
        if(rentedCarId==-1){
            return false;
        }
        return true;
}

    public void printCustomerInfo() {
        System.out.println("Customer id: " + getId());
        System.out.println("Customer Name: " + getName());
        System.out.println("Customer phone: " + getPhone());
        System.out.println("Customer rented car id: " + getRentedCarId());
        System.out.println("Customer total paid: " + getTotalPaid());
        System.out.println("Customer rented days: " + getRentedDays());

    }
}
