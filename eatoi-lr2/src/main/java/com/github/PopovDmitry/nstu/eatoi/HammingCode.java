package com.github.PopovDmitry.nstu.eatoi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class HammingCode {

    public static void coding(int k, int[] messageArr) {


        int n=k;
        int r;

        List<Integer> rsList = new ArrayList<>();

        for (r = 0; Math.pow(2,r)<n; r++) {
            n++;
            rsList.add((int) Math.pow(2,r));
        }
        int[] encodedMessage = new int[n+2]; // Будем заполнять с индекса = 1
        encodedMessage[0] = -10;

        // Сдвигаем информационные разряды
        for (int i = 1, j = 0; i<n+1; i++)
                if (!rsList.contains(i)) {
                    encodedMessage[i] = messageArr[j];
                    j++;

                } else {
                    encodedMessage[i] = -1;
                }
        System.out.println("Сообщение со сдвигами: " + Arrays.toString(encodedMessage));

        Hashtable<Integer, List<Integer>> hashtable = new Hashtable<>();

        // Получаем хэш-таблицу: Информационный разряд| составляющие его проверочные разряды
        for (int i = 1; i<n+1; i++) {
            List<Integer> list = new ArrayList<>();
            if (encodedMessage[i] != -1) { // Тогда нужно подобрать проверочные биты для этого информационного
                char[] chars = new StringBuilder(Integer.toBinaryString(i))
                        .reverse()
                        .toString()
                        .toCharArray();

                for (int j = 0; j < chars.length; j++)
                    if (chars[j] == '1') {
                        list.add((int) Math.pow(2, j));
                    }
            }
            hashtable.put(i, list);
           // System.out.println("list = " + list);
        }


        for (int i = 1; i<n+1; i++) {
            AtomicInteger newEll = new AtomicInteger(0);
            if (encodedMessage[i] == -1) {
                int finalI1 = i;
                hashtable.forEach((key, value) -> {
                    if (value.contains(finalI1)) {
                        newEll.set(newEll.get() + encodedMessage[key]);
                      //  System.out.println("Формируем "+ finalI1 + "\n + " + _encodedMessage[key] + " a["+ key+"]");
                    }
                });
                encodedMessage[i] = newEll.get() % 2;
            }
            encodedMessage[n+1] += encodedMessage[i];
        }
        encodedMessage[n+1] %= 2;



        System.out.println("Закодированное сообщение: ");
        for (int i = 1; i<encodedMessage.length;i++)
            System.out.print(encodedMessage[i]);

        System.out.println("\n");

    }


    public static void decoding(int n, int[] encodedMessage0) {

        // Сдвинем enMas на 1 вправо, для установки индексов с 1
        int[] encodedMessage = new int[n+1];
        if (n + 1 - 1 >= 0) System.arraycopy(encodedMessage0, 0, encodedMessage, 1, n + 1 - 1);


        List<Integer> rsList = new ArrayList<>();

        for (int i = 0; i <n+1; i++) {
            if (Math.pow(2,i) < encodedMessage.length)
            rsList.add((int) Math.pow(2,i)); // В этих индексах проверочные разряды
        }


        Hashtable<Integer, List<Integer>> hashtable = new Hashtable<>();

        // Получаем хэш-таблицу: Информационный разряд| составляющие его проверочные разряды
        for (int i = 1; i<n+1; i++) {
            List<Integer> list = new ArrayList<>();
            if (!rsList.contains(i)) { //!! Тогда нужно подобрать проверочные биты для этого информационного
                char[] chars = new StringBuilder(Integer.toBinaryString(i))
                        .reverse()
                        .toString()
                        .toCharArray();

                for (int j = 0; j < chars.length; j++)
                    if (chars[j] == '1') {
                        list.add((int) Math.pow(2, j));
                    }
            }
            hashtable.put(i, list);
           // System.out.println("list = " + list);
        }


        int sP = 0;

        StringBuilder sH = new StringBuilder();

        for (int i = 1; i<encodedMessage.length-1; i++) {
            int sum;
            AtomicInteger newEll = new AtomicInteger(0);
            if (rsList.contains(i)) { // Нашли проверочный разряд
                int finalI1 = i;
                hashtable.forEach((key, value) -> {
                    if (value.contains(finalI1)) {
                        newEll.set(newEll.get() + encodedMessage[key]);
                        //  System.out.println("Формируем "+ finalI1 + "\n + " + _encodedMessage[key] + " a["+ key+"]");
                    }
                });

                sum = (newEll.get() + encodedMessage[i]) % 2;
                sH.append(sum);

            }


           sP += encodedMessage[i];
        }
        sH.reverse(); // String 011

        int sh = Integer.parseInt(String.valueOf(sH),2); // int 11
        System.out.println("Sh (в 10ой сс) = " + sh);

        sP %= 2;

        sP = (encodedMessage[encodedMessage.length-1] == sP) ? 0:1;

        System.out.println("Sp = " + sP);


        if (sh == 0) {
            if (sP == 0) {
                System.out.println("Ошибки нет\nДекодирование разрешено\n");


            } else {
                System.out.println("Ошибка в ОПЧ\nДекодирование разрешено\n");
            }
            System.out.print("Декодированное сообщение: ");
            for (int i = 1; i<encodedMessage.length-1; i++)
                if (!rsList.contains(i)) {
                    System.out.print(encodedMessage[i]);
                }
            System.out.println("\n");

        } else {
            if (sP == 0) {
                System.out.println("Двойная ошибка\nДекодирование запрещено\n");
            } else {
                System.out.println("Одиночная ошибка\nДекодирование после коррекции\n");
                encodedMessage[sh] = (encodedMessage[sh] == 0) ? 1:0;
                System.out.print("Скорректированное сообщение: ");
                for (int i = 1; i < encodedMessage.length; i++)
                    System.out.print(encodedMessage[i]);

                System.out.print("\nДекодированное сообщение: ");
                for (int i = 1; i<encodedMessage.length-1; i++)
                    if (!rsList.contains(i)) {
                        System.out.print(encodedMessage[i]);
                    }
                System.out.println("\n");
            }
        }


    }


}