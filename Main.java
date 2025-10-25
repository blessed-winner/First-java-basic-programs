package com.practice.Learning;

import java.text.NumberFormat;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Principal:");
        int P = scanner.nextInt();
        System.out.print("Annual rate:");
        float r = scanner.nextFloat();
        System.out.print("Period(Years):");
        int n = scanner.nextInt();

        float monthlyRate = (r / 100) / 12;
        int totalPayments = n * 12;

        double M = P * (monthlyRate*Math.pow((1 + monthlyRate),totalPayments)) / (Math.pow((1 + monthlyRate),totalPayments) - 1);

        String result = NumberFormat.getCurrencyInstance().format(M);

        System.out.println("Mortgage:" + result);
    }
}


