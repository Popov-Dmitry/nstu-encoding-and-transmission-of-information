package com.github.PopovDmitry.nstu.eatoi;

import java.math.BigInteger;
import java.util.Scanner;

import static com.github.PopovDmitry.nstu.eatoi.HammingCode.coding;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите мощность кода: ");
        int m = scanner.nextInt();
        System.out.println();

        int choice;

        while (true) {
            System.out.println("0 - Выход\n1 - Кодирование\n2 - Декодирование");

            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Введите передаваемое сообщение: ");
                    BigInteger message = scanner.nextBigInteger();

                    int[] messageArr = new int[message.toString().length()];


                    for (int i = message.toString().length() - 1; i != -1; i--) {
                        messageArr[i] = message.mod(BigInteger.valueOf(10)).intValue();
                        message = message.divide(BigInteger.valueOf(10));
                    }

                    HammingCode.coding(m, messageArr.length, messageArr);

                }

                case 2 -> {
                    System.out.print("Введите закодированное сообщение: ");
                }

                case 0 -> System.exit(0);

                default -> System.out.println("Выберите 1 или 2");
            }
        }


    }

}
