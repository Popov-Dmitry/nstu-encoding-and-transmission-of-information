package com.github.Popov_Dmitry.nstu.eatoi;

import java.math.BigInteger;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Matrix matrix = new Matrix();
        Scanner scanner = new Scanner(System.in);
        int choice = 1;

        while (choice != 0) {
        System.out.println("0 - Exit\n1 - Coding\n2 - Decoding");

        choice = scanner.nextInt();

        switch (choice) {

            case 1:
                System.out.print("Enter your message: ");
                long message = scanner.nextLong();

                int[] messageArr = new int[matrix.getRowP()];
                long mes = message;

                for (int i = matrix.getRowP() - 1; i != -1; i--) {
                    messageArr[i] = (int) (mes % 10);
                    mes = mes / 10;
                }

                Coding coding = new Coding(messageArr, matrix);
                break;

            case 2:
                System.out.print("Enter encoded message: ");
                BigInteger message2 = scanner.nextBigInteger();

                int[] messageArr2 = new int[matrix.getColumnH()];

                for (int i = matrix.getColumnH() - 1; i != -1; i--) {
                messageArr2[i] = message2.mod(new BigInteger(String.valueOf(10))).intValue();
                message2 = message2.divide(new BigInteger(String.valueOf(10)));
                }

                Decoding decoding = new Decoding(messageArr2);
                break;

            case 0: System.exit(0);

            default:
                System.out.println("Enter 1 or 2");
        }
        }
    }
}
