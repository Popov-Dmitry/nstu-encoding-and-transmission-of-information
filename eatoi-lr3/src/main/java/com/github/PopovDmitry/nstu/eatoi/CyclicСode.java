package com.github.PopovDmitry.nstu.eatoi;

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
        System.out.print("Закодированное сообщение: ");
        for (int i = encodedMessage.length-1; i > -1 ; i--) {
            if (encodedMessage[i] == 1)
                System.out.print("x^" + i + " ");
        }
        System.out.println();
    }

    public static void decodingCC(int [] encodedMessage, int [] polynomialCoefficients){

    }

}
