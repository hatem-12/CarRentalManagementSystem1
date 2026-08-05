package Classes;

import java.sql.SQLOutput;

public class LuxuryCar extends Car{
   private double insuranceFee;
     private final int  minimumRentalDays=3;
    public LuxuryCar(int id, String brand, String model, int year, double pricePerDay,double insuranceFee){
super(id,brand,model,year,pricePerDay);
setInsuranceFee(insuranceFee);
     }
    public double getInsuranceFee() {
        return insuranceFee;
    }

    @Override
    public boolean isLuxury() {
        return true;
    }
    @Override
    public double   totalCost(int numDays){
        double totalPrice=(getPricePerDay()*numDays+insuranceFee);
        return (totalPrice*getTaxRate()+totalPrice);
    }

    public void setInsuranceFee(double insuranceFee) {
        if(insuranceFee>0){
            this.insuranceFee = insuranceFee;
        }
    }

    public int getMinimumRentalDays() {
        return minimumRentalDays;
    }
}
