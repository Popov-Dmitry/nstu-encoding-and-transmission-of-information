package com.github.Popov_Dmitry.nstu.eatoi;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Matrix matrix = new Matrix();

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your message: ");
        long message = scanner.nextLong();
        scanner.close();

        int[] messageArr = new int [matrix.getRowP()];
        long mes = message;

        for (int i = matrix.getRowP() - 1; i!=-1; i--) {
            messageArr[i] = (int)(mes % 10);
            mes = mes / 10;
        }

        Coding coding = new Coding(messageArr, matrix);
        //Matrix matrix = new Matrix();
    }

}
