package com.github.PopovDmitry.nstu.eatoi;

import java.util.Arrays;
import java.util.Scanner;


public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.print("Введите коэффициенты порождающего полинома: ");
        int[] polynomialCoefficients = input();


        int choice;

        while (true) {
            System.out.print("\n0 - Выход   1 - Кодирование   2 - Декодирование   ");

            choice = scanner.nextInt();

            System.out.println();

            switch (choice) {
                case 1 -> {
                    System.out.print("Введите передаваемое сообщение: ");

                    int[] messageArr = input();

                    CyclicСode.codingCC(messageArr, polynomialCoefficients);

                }

                case 2 -> {
                    System.out.print("Введите закодированное сообщение: ");

                    int[] encodedMessage = input();

                    CyclicСode.decodingCC(encodedMessage, polynomialCoefficients);
                }

                case 0 -> System.exit(0);

                default -> System.out.println("Выберите 1 или 2");
            }
        }


    }

    public static int[] input() {
        String message = scanner.next();
        message = new StringBuilder(message).reverse().toString(); // Надо ли при декодинге?

        int[] inputArr = new int[message.length()];

        char[] chars = message.toCharArray();

        for (int i = 0; i < message.length(); i++) {
            inputArr[i] = Integer.parseInt(String.valueOf(chars[i]));
        }

        return inputArr;
    }

}