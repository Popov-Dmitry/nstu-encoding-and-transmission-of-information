package com.github.Popov_Dmitry.nstu.eatoi;

import java.math.BigInteger;
import java.util.Date;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);
        int choice = 1;


        System.out.print("Количествово информационных разрядов в сообщении k = ");
        int k = scanner.nextInt();
        System.out.print("Общая длина кода n = ");
        int n = scanner.nextInt();

        Matrix matrix = new Matrix(k, n);

        System.out.println("\nВведите матрицу Q["+k+"]["+ (n-k) +"]");

        BigInteger matrixPBigInt = scanner.nextBigInteger();

//        System.out.println("\n"+matrixPBigInt);

        for (int i = k-1; i != -1; i--)
            for (int j = n-k-1; j != -1; j--)
            {
                matrix.setMatrixEll(matrixPBigInt.mod(new BigInteger(String.valueOf(10))).intValue(), i,j);
                matrixPBigInt = matrixPBigInt.divide(new BigInteger(String.valueOf(10)));
            }

        matrix.fillingTheMatrixH();
        matrix.matrixPrint();

        while (choice != 0) {
        System.out.println("0 - Выход\n1 - Кодирование\n2 - Декодирование");

        choice = scanner.nextInt();

        switch (choice) {

            case 1:
                System.out.print("Введите передаваемое сообщение: ");
                long message = scanner.nextLong();

                int[] messageArr = new int[matrix.getRowP()];

                for (int i = matrix.getRowP() - 1; i != -1; i--) {
                    messageArr[i] = (int) (message % 10);
                    message = message / 10;
                }

                Coding coding = new Coding(messageArr, matrix);
                coding.printEncodedMessageArr();
                break;

            case 2:
                System.out.print("Введите закодированное сообщение: ");
                BigInteger message2 = scanner.nextBigInteger();

                int[] messageArr2 = new int[matrix.getColumnH()];

                for (int i = matrix.getColumnH() - 1; i != -1; i--) {
                messageArr2[i] = message2.mod(new BigInteger(String.valueOf(10))).intValue();
                message2 = message2.divide(new BigInteger(String.valueOf(10)));
                }

                Decoding decoding = new Decoding(messageArr2, matrix);
                break;

            case 0: System.exit(0);

            default:
                System.out.println("Выберите 1 или 2");
        }
        }


    }
}


 // P = 100000000000000011000010000000000000001100001000000000000000110000100000000000000011000010000000000011001000001000000000010100000000100000000001010000000010000000000101000000001000000011010000000000100000001101000000000010000011110000000000001000001111000000000000100011111000000000000010010111000000000000001010011000000000000000110001

    // Q = 11000011000011000011110011010001010001011101001101111100111111111101111001110001
//1111001000111010
//111100100011101000111

//1110111000110101
//111010100011010100010