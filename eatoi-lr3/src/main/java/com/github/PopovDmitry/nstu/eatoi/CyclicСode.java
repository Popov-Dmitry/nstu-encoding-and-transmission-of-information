package com.github.PopovDmitry.nstu.eatoi;

import java.util.*;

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

        int[] encodedMessage2 = new int[encodedMessage.length];
        System.arraycopy(encodedMessage, 0, encodedMessage2, 0, encodedMessage.length);

        List<int []> result = divisionOfPolynomials(encodedMessage2, polynomialCoefficients);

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
            errorCorrection(encodedMessage, polynomialCoefficients, result);
        }
    }


    public static void errorCorrection(int[] encodedMessage, int[] polynomialCoefficients, List<int[]> result) {

//        System.out.println("Сообщение пришло в errorCorrection: "+ Arrays.toString(encodedMessage));
        int[] encodedMessageOrig = new int[encodedMessage.length];
        System.arraycopy(encodedMessage, 0, encodedMessageOrig, 0, encodedMessage.length);

        Hashtable<String, List<int[]>> tableVS = vectorsAndSyndromes(encodedMessage.length, polynomialCoefficients);
        List<int[]> syndromeTable = tableVS.get("s");
        List<int[]> vectorsTable = tableVS.get("v");
//        System.out.println("Таблица векторов: " );
//         for (int[] v : vectorsTable) {
//            System.out.println(Arrays.toString(v));
//        }

        int[] syndrome = result.get(0);
//        System.out.println("Исходное сообщение: " + Arrays.toString(encodedMessage) + "/nЧастное: " + Arrays.toString(result.get(1)) + "\nОстаток/Syndrome: " + Arrays.toString(result.get(0)));


        boolean a = false;
        int poz = 0;

        while (!a) {

            boolean c = false;

            for (int i = 0; i < syndromeTable.size(); i++) { // Просматриваем таблицу синдромов

                if (Arrays.equals(syndrome, syndromeTable.get(i)) && poz==0) {        // если нашли совпадение, то исправляем ошибку

                    for (int j = 0; j < vectorsTable.get(i).length; j++) {
                        encodedMessage[j] = (vectorsTable.get(i)[j] + encodedMessage[j]) % 2; // коррекция сообщения
                    }

//                System.out.println("\nДанному синдрому соответствует вектор: " + Arrays.toString(vectorsTable.get(i)));
//                System.out.println("Исправленное закодированное сообщение: "+ Arrays.toString(encodedMessage));

                    List<int[]> answer = divisionOfPolynomials(encodedMessage, polynomialCoefficients); // декодирование скорректируемого сообщения

                    boolean flagPrint = false;                          // Вывод на экран
                    System.out.print("Декодированное сообщение: ");
                    for (int k = answer.get(1).length - 1; k > -1; k--) {
                        if (answer.get(1)[k] == 1) flagPrint = true;
                        if (flagPrint)
                            System.out.print(answer.get(1)[k]);
                    }
                    System.out.println();

                    a = true;
                    c = true;
                    break;
                }

                if (Arrays.equals(syndrome, syndromeTable.get(i)) && poz!=0) {
//                    System.out.println("Нужно сдвинуть найденный вектор на " + poz + " позиций");

                    for (int j = 0; j < vectorsTable.get(i).length-poz; j++) {
                        vectorsTable.get(i)[j] = vectorsTable.get(i)[j+poz];
                    }
                    for (int j = vectorsTable.get(i).length-1; j >= vectorsTable.get(i).length-poz; j--) {
                        vectorsTable.get(i)[j] = 0;
                    }

//                    System.out.println("Сообщение до исправления: "+ Arrays.toString(encodedMessage));

                    for (int j = 0; j < vectorsTable.get(i).length; j++) {
                        encodedMessageOrig[j] = (vectorsTable.get(i)[j] + encodedMessageOrig[j]) % 2; // коррекция сообщения
                    }

                System.out.println("\nДанному синдрому соответствует вектор: " + Arrays.toString(vectorsTable.get(i)));
                System.out.println("Исправленное закодированное сообщение: "+ Arrays.toString(encodedMessageOrig));

                    List<int[]> answer = divisionOfPolynomials(encodedMessageOrig, polynomialCoefficients); // декодирование скорректируемого сообщения

                    boolean flagPrint = false;                          // Вывод на экран
                    System.out.print("Декодированное сообщение: ");
                    for (int k = answer.get(1).length - 1; k > -1; k--) {
                        if (answer.get(1)[k] == 1) flagPrint = true;
                        if (flagPrint)
                            System.out.print(answer.get(1)[k]);
                    }
                    System.out.println();

                    poz = 0;
                    a = true;
                    c = true;
                    break;
                }
            }

            // Выполняем сдвиг
           if (!c) {


//            for (int j = encodedMessage.length-1; j > 0; j--) {
//                encodedMessage[j] = encodedMessage[j - 1];
//            }
//            encodedMessage[0] = 0;

            //Рассчитываем новое сообщение и синдром
               int[] encodedMessage2 = new int[encodedMessage.length+1];
               System.arraycopy(encodedMessage, 0, encodedMessage2, 1, encodedMessage.length);
               encodedMessage2[0] = 0;

               poz++;

               encodedMessage = encodedMessage2;

               System.arraycopy(divisionOfPolynomials(encodedMessage2, polynomialCoefficients).get(0), 0, syndrome, 0, syndrome.length);

            boolean b = false;

            for (int k : encodedMessage) {
                if (k == 1) {
                    b = true;
                }
            }

            if (!b) {
                a = true;
                System.out.println("Такой синдром не найден");
            }

        }

    }

    }


    public static Hashtable<String, List<int[]>> vectorsAndSyndromes(int n, int[] polynomialCoefficients) {
        int d = 0, r;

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

        for (int i = 1; i < Math.pow(2, n); i++) {
            String binary = Integer.toBinaryString(i);
            if (binary.length() != n || binary.startsWith("0")) {
                continue;
            }

            char[] chars = binary.toCharArray();

            int[] nums = new int[n];
            for (int j = 0; j < n; j++) {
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

                System.arraycopy(nums2, 0, nums, 0, nums.length);

                int[] a = new int[nums2.length];
                System.arraycopy(nums2, 0, a, 0, nums2.length);

                vectorsTable.add(a);
               // System.out.println("Вектор: " + Arrays.toString(a));

                syndromeTable.add((divisionOfPolynomials(nums,polynomialCoefficients)).get(0));

            }

        }
        System.out.println();
//        for (int[] s : syndromeTable) {
//            System.out.println("Синдром: " + Arrays.toString(s));
//        }
        Hashtable<String, List<int[]>> tableVS = new Hashtable<>();
        tableVS.put("v",vectorsTable);
        tableVS.put("s",syndromeTable);

//        System.out.println("Таблица векторов: " );
//        for (int[] v : vectorsTable) {
//            System.out.println(Arrays.toString(v));
//        }

        return tableVS;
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


















