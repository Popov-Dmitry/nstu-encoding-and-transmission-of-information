package com.github.PopovDmitry.nstu.eatoi;

import java.util.Scanner;


public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        while (true) {
            System.out.println("0 - Выход\n1 - Кодирование\n2 - Декодирование");

            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Введите передаваемое сообщение: ");

                    int[] messageArr = input();

                    HammingCode.coding(messageArr.length, messageArr);

                }

                case 2 -> {
                    System.out.print("Введите закодированное сообщение: ");

                    int[] encodedMessage = input();

                    HammingCode.decoding(encodedMessage.length, encodedMessage);
                }

                case 0 -> System.exit(0);

                default -> System.out.println("Выберите 1 или 2");
            }
        }


    }

    public static int[] input() {
        String message = scanner.next();

        int[] inputArr = new int[message.length()];

        char[] chars = message.toCharArray();

        for (int i = 0; i < message.length(); i++) {
            inputArr[i] = Integer.parseInt(String.valueOf(chars[i]));
        }

        return inputArr;
    }

}
