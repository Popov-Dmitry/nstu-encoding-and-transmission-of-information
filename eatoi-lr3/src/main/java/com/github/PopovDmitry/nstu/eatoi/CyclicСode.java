package com.github.PopovDmitry.nstu.eatoi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class CyclicСode {

    public static void codingCC(int [] messageArr, int [] polynomialCoefficients) {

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

        List<int []> result = divisionOfPolynomials(encodedMessage, polynomialCoefficients);

        int s = 0;

        for (int i = 0; i < result.get(0).length; i++) {
            s += result.get(0)[i];
            }

        if (s == 0) {
            System.out.println("Сообщение было передано корректно ->");

            boolean flagPrint = false;
            System.out.print("Декодированное сообщение: ");
            for (int j = result.get(1).length-1; j > -1 ; j--) {
                if (result.get(1)[j]==1) flagPrint = true;
                if (flagPrint)
                    System.out.print(result.get(1)[j]);
            }

            System.out.println();
        } else { // Сообщение было передано с ошибками
            errorCorrection(encodedMessage, polynomialCoefficients, encodedMessage);
        }
    }

    public static void errorCorrection(int[] encodedMessage, int[] polynomialCoefficients, int[] syndrome) {
        int d = 0, r;
        int k = encodedMessage.length - polynomialCoefficients.length + 1;

        for (int polynomialCoefficient : polynomialCoefficients) {
            if (polynomialCoefficient == 1) {
                d++;
            }
        }

        if (d % 2 == 0) {
            r = (d - 2) / 2; //s = r + 1
        } else {
            r = (d - 1) / 2;
        }
         System.out.println("d: " + d + ", r: " + r);

        List<int []> vectorsTable = new ArrayList<>();
        List<int []> syndromeTable = new ArrayList<>();

        for (int i = 1; i < Math.pow(2, k); i++) {
            String binary = Integer.toBinaryString(i);
            if (binary.length() != k || binary.startsWith("0")) {
                continue;
            }

            char[] chars = binary.toCharArray();

            int[] nums = new int[k];
            for (int j = 0; j < k; j++) {
                nums[j] = Integer.parseInt(String.valueOf(chars[j]));
            }

            int onesCount = 0;
            for (int num : nums) {
                if (num == 1) {
                    onesCount++;
                }
            }
            if (onesCount <= r) {

                int[] nums2 = new int[nums.length];
                for (int j = 0; j < nums.length; j++) {
                    nums2[j] = nums[nums.length-1-j];
                }

                nums = nums2;
                vectorsTable.add(nums);
                System.out.println("Вектор: " + Arrays.toString(nums));

                syndromeTable.add((divisionOfPolynomials(nums,polynomialCoefficients)).get(0));

            }

        }
        System.out.println();
        for (int[] s : syndromeTable) {
            System.out.println("Синдром: " + Arrays.toString(s));
        }
    }

    public static List<int []> divisionOfPolynomials(int [] dividend, int [] divider) {

        int[] quotient = new int[dividend.length]; // Частное - quotient
        int[] subtrahend = new int[dividend.length]; // Вычитаемое - subtrahend

        int highDegDividend = dividend.length-1;
        int highDegDivider = divider.length - 1;

        while (highDegDividend - highDegDivider >= 0) {
            int res = highDegDividend - highDegDivider;
            quotient[res] = 1;

            for (int i = 0; i < divider.length; i++) {
                if (divider[i] == 1)
                    subtrahend[res+i] = 1;
            }

            for (int i = 0; i < dividend.length; i++) {
                dividend[i] = (dividend[i] + subtrahend[i]) % 2;
            }

            for (int i = dividend.length - 1; i > -1 ; i--) {

                if (dividend[i] == 1) {
                    highDegDividend = i;
                    break;
                }
                highDegDividend = -1;
            }

            Arrays.fill(subtrahend,0);

        }

        List<int []> divisionResult = new ArrayList<>();
        divisionResult.add(dividend); // Остаток
        divisionResult.add(quotient); // Частное

        return divisionResult;
    }


}
