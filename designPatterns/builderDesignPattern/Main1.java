package builderDesignPattern;

import builderDesignPattern.Car.CarBuilder;

public class Main1 {
    public static void main(String[] args) {
        Car car = new CarBuilder().setName("swift")
                    .setCompany("maruti")
                    .setNumber(9350)
                    .setModel("2019")
                    .build();

      System.out.println(car.toString());
    }
}
