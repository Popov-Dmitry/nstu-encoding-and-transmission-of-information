package com.github.PopovDmitry.nstu.eatoi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class HammingCode {

    private static int _m;
    private static int _k;
    private static int _n;
    private static int _r;
    private static int[] _massageArr;
    private static int[] _encodedMessage;

    public static void coding(int m, int k, int[] messageArr) {
       _m = m;
       _k = k;
       _massageArr = messageArr;

        _n=k;

        List<Integer> rsList = new ArrayList<>();

        for (_r = 0; Math.pow(2,_r)<_n; _r++) {
            _n++;
            rsList.add((int) Math.pow(2,_r));
        }
        _encodedMessage = new int[_n+2]; // Будем заполнять с индекса = 1
        _encodedMessage[0] = -10;

        // Сдвигаем информационные разряды
        for (int i = 1, j = 0; i<_n+1; i++)
                if (!rsList.contains(i)) {
                    _encodedMessage[i] = messageArr[j];
                    j++;

                } else {
                    _encodedMessage[i] = -1;
                }
        System.out.println("Сообщение со сдвигами: " + Arrays.toString(_encodedMessage)); // 0 | -1 -1 1 -1 0 0 1 | 0

        Hashtable<Integer, List<Integer>> hashtable = new Hashtable<>();

        // Получаем хэш-таблицу: Информационный разряд| составляющие его проверочные разряды
        for (int i = 1; i<_n+1; i++) {
            List<Integer> list = new ArrayList<>();
            if (_encodedMessage[i] != -1) { // Тогда нужно подобрать проверочные биты для этого информационного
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


        for (int i = 1; i<_n+1; i++) {
            AtomicInteger newEll = new AtomicInteger(0);
            if (_encodedMessage[i] == -1) {
                int finalI1 = i;
                hashtable.forEach((key, value) -> {
                    if (value.contains(finalI1)) {
                        newEll.set(newEll.get() + _encodedMessage[key]);
                      //  System.out.println("Формируем "+ finalI1 + "\n + " + _encodedMessage[key] + " a["+ key+"]");
                    }
                });
                _encodedMessage[i] = newEll.get() % 2;
            }
            _encodedMessage[_n+1] += _encodedMessage[i];
        }
        _encodedMessage[_n+1] %= 2;



        System.out.println("Закодированное сообщение: ");
        for (int i = 1; i<_encodedMessage.length;i++)
            System.out.print(_encodedMessage[i]);

        System.out.println("\n");

    }

}
