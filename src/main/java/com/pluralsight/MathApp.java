package com.pluralsight;

public class MathApp {
    public static void main(String[] args) {
        int bobSalary = 4500;
        int garySalary = 5750;
        String message  = "The highes salary is ";
        int highestSalary = Math.max(bobSalary,garySalary);
        System.out.println(message + highestSalary);


        int carPrice = 15000;
        int truckPrice = 28000;
        String mainText = "The smallest price ";
        int minPrice = Math.min(carPrice,truckPrice);
        System.out.println(mainText + minPrice);

        double radius = 7.25;
        double areaOfCircle = Math.PI * radius * radius;
        String areaMessage = "The area of a circle ";
        System.out.println(areaMessage + areaOfCircle);

        double squareRoot = 5.0;
        double squareCalculation = Math.sqrt(squareRoot);
        System.out.println(squareCalculation);



    }
}
