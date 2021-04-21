package com.github.Popov_Dmitry.nstu.eatoi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class VectorsAndSyndromes {

    int [][] sMatr;
    int [][] vMatr;
    int n;

    public VectorsAndSyndromes(int d, Matrix matrix, int[] originalSyndrome, int[] origEncodedMessageArr) {

        int t = (int)Math.floor((d - 1)/2);
        System.out.println("t = " + t);

        n = matrix.getColumnH();

        // Получаем матрицу векторов
        vMatr = new int[(int)Math.pow(n,t)][n];
        sMatr = new int[(int)Math.pow(n,t)][matrix.getRowH()];

//        for (int i = 0; i < n; i++)
//            for (int j = 0; j < n; j++)
//                if (i == j) {
//                    vMatr[i][j] = 1;
//                    break;
//                }

        vectorsGenerator(matrix);


//        int[][] vT = new int[n][1];
//
//        // Получаем матрицу с синдромами
//        for (int i = 0; i < (int)Math.pow(n,t); i++) { // Для каждого массива, хранящего вектор
//            for (int j=0; j < n; j++) // Превращаем вектор в колонку
//                vT[j][0] = vMatr[i][j];
//
//            int[][] matrixH = matrix.getMatrixH();
//
//            int[] res = new int[matrixH.length];
//
//            for (int c = 0; c < matrixH.length; c++) { // Умножаем вектор в форме колонки на матрицу H
//                for (int k = 0; k < vT.length; k++) {
//                    res[c] += matrixH[c][k] * vT[k][0];
//                }
//                res[c] = res[c] % 2;
//            }
//
//            for (int c = 0; c < matrix.getRowH(); c++)
//                sMatr[i][c] = res[c];
//        }

//        System.out.println("Вектора: \n");
//        matrixPrint(vMatr);
//        System.out.println("\nСиндромы: \n");
//        matrixPrint(sMatr);

        boolean flag = false;
        int syndromeNumber = -1;

        // Поиск номера синдрома и вектора, в которых ошибка
        block : for (int i = 0; i < sMatr.length; i++)
            for (int j = 0; j < sMatr[0].length; j++)
                if (sMatr[i][j] == originalSyndrome[j]) {
                    if (j == sMatr[0].length - 1) {
                        syndromeNumber = i;
                        break block;
                    }
                } else {

                    break;
                }
        System.out.println("Номер синдрома в таблице = " + syndromeNumber ); // Счет номеров синдромов идет с 0!

        // Исправляем ошибку в сообщении
        for (int i = 0; i < vMatr[0].length; i++)
            origEncodedMessageArr[i] = (origEncodedMessageArr[i] + vMatr[syndromeNumber][i]) % 2;

        System.out.print("Исправленное сообщение: ");

        int[] decodedMessageArr = new int[matrix.getRowP()];
        for (int i = 0; i < matrix.getRowP(); i++) {
            decodedMessageArr[i] = origEncodedMessageArr[i];
            System.out.print(decodedMessageArr[i]);
        }
        System.out.println("\n");

    }

    public void matrixPrint (int[][] matr) {
        for (int i = 0; i < matr.length; i++) {
            for (int j = 0; j < matr[0].length; j++) {
                System.out.print(matr[i][j] + "\t"); //вывод элементов массива
            }
            System.out.println("\n");
        }
    }


    private final List<String> allVectors = new ArrayList<>();
    private final List<String> vectors = new ArrayList<>();

    private void vectorsGenerator(Matrix matrix) {
        long m = (long) Math.pow(2, n);
        for(int i = 1; i < m; i++) {
            String binary = Integer.toBinaryString(i);
            while(binary.length() != n) {
                binary = "0" + binary;
            }
            allVectors.add(binary);
        }


        for(int errorsCount = 1; errorsCount < n; errorsCount++) {
            for (int i = 0; i < allVectors.size(); i++) {
                char[] chars = allVectors.get(i).toCharArray();
                int num = 0;
                for (int j = 0; j < chars.length; j++) {
                    num += Integer.parseInt(String.valueOf(chars[j]));
                }
                if (num == errorsCount) {
                    vectors.add(allVectors.get(i));
                }
            }
        }
//        for (int i = 0; i < 30; i++) {
//            System.out.println(vectors.get(i));
//        }
//        System.out.println(vectors);
        syndromes(matrix);
    }

    private void syndromes(Matrix matrix) {
        int[][] vT = new int[n][1];

        int num;
        boolean flag = true;
        int errorsCorrectingCount = 0;
        boolean a = true;
        // Получаем матрицу с синдромами
        while (flag) {
            for (int i = 0; i < Math.pow(2, n); i++) { // Для каждого массива, хранящего вектор
                {
                    char[] chars = vectors.get(i).toCharArray();
                    num = 0;
                    for (int j = 0; j < n; j++) { // Превращаем вектор в колонку
                        vT[j][0] = Integer.parseInt(String.valueOf(chars[j]));
                        if (vT[j][0] == 1)
                            num++;
                    }
                }

                System.out.println(Arrays.deepToString(vT));


                int[][] matrixH = matrix.getMatrixH();

                int[] res = new int[matrixH.length];

                for (int c = 0; c < matrixH.length; c++) { // Умножаем вектор в форме колонки на матрицу H
                    for (int k = 0; k < vT.length; k++) {
                        res[c] += matrixH[c][k] * vT[k][0];
                    }
                    res[c] = res[c] % 2;
                }


                boolean contains = false;
                for (int[] ints : sMatr) {
                    if (Arrays.equals(res, ints)) {
                        System.out.println("Синдромы совпали. Заканчиваем построение таблицы.");
                        System.out.println(Arrays.toString(res));
                        contains = true;
                        errorsCorrectingCount = num - 1;
                        break;
                    }
                }

                if (!contains) {
                    System.out.println("Добавлен уникальный синдром: ");
                    for (int c = 0; c < matrix.getRowH(); c++) {
                        sMatr[i][c] = res[c];

                        System.out.print(res[c] + " ");
                    }
                    a = false;

                }

                else {
                    flag = false;
                    break;
                }
                System.out.println();

            }
        }
        System.out.println(errorsCorrectingCount);

    }


}


//1 0 0 0
//0 1 0 0
//0 0 1 0
//0 0 0 1
//
//1 1 0 0
//1 0 1 0
//1 0 0 1
//0 1 1 0
//0 1 0 1
//0 0 1 1
//
//1 1 1 0
//1 1 0 1
//1 0 1 1
//0 1 1 1
