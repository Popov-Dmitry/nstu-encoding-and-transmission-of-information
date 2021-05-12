package com.github.PopovDmitry.nstu.eatoi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CyclicСode {

    public static void codingCC(int [] messageArr, int [] polynomialCoefficients){
        int[] encodedMessage = new int[messageArr.length + polynomialCoefficients.length - 1];
        for (int i = 0; i < messageArr.length; i++) {
            for (int j = 0; j < polynomialCoefficients.length; j++) {
                encodedMessage[i+j] += messageArr[i] * polynomialCoefficients[j];
            }
        }
        for (int i = 0; i < encodedMessage.length; i++) {
            encodedMessage[i] %= 2;
        }
        System.out.print("Закодированный полином: ");
        for (int i = encodedMessage.length-1; i > -1 ; i--) {
            if (encodedMessage[i] == 1) {
                System.out.print("x^" + i + " "); // Закодированное сообщение в форме полинома

            }
        }

        System.out.print("\nЗакодированное сообщение: ");
        for (int i = encodedMessage.length-1; i > -1 ; i--) {
            System.out.print(encodedMessage[i]);
        }
        System.out.println();
    }

    public static void decodingCC(int [] encodedMessage, int [] polynomialCoefficients){

        int[] quotient = new int[encodedMessage.length]; // Частное - quotient
        int[] subtrahend = new int[encodedMessage.length]; // Вычитаемое - subtrahend

        int highDegEncod = encodedMessage.length-1;
        int highDegPol = polynomialCoefficients.length - 1;

        while (highDegEncod - highDegPol >= 0) {
           int res = highDegEncod - highDegPol;
           quotient[res] = 1;

            for (int i = 0; i < polynomialCoefficients.length; i++) {
                if (polynomialCoefficients[i] == 1)
                    subtrahend[res+i] = 1;
            }


            for (int i = 0; i < encodedMessage.length; i++) {
                encodedMessage[i] = (encodedMessage[i] + subtrahend[i]) % 2;
            }

//            highDegPol--;
//            while (polynomialCoefficients[highDegPol] != 1) {
//                highDegPol--;
//            }

            boolean syndromZero = true;
            for (int i = encodedMessage.length - 1; i > -1 ; i--) {

                if (encodedMessage[i] == 1) {
                    highDegEncod = i;
                    syndromZero = false;
                    break;
                }
                if(syndromZero)
                    highDegEncod = -1;
            }


            Arrays.fill(subtrahend,0);
        }


        if (highDegEncod == -1) {
            System.out.println("Сообщение было передано корректно ->");
            System.out.print("Декодированное сообщение: ");
            for (int i = quotient.length-1; i > -1 ; i--) {
                System.out.print(quotient[i]);
            }
        }
    }

}
