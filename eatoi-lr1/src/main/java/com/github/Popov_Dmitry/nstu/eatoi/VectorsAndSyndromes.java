package com.github.Popov_Dmitry.nstu.eatoi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class VectorsAndSyndromes {

    private Matrix matrix;
    private int r;
    private int foundedD;
    private final List<int[]> probablyVectors = new ArrayList<>();
    private final List<int[]> vectors = new ArrayList<>();

    public VectorsAndSyndromes(Matrix matrix, int[] originalSyndrome, int[] origEncodedMessageArr) {
        foundedD = matrix.getN();
        this.matrix = matrix;
//        int t = (int)Math.floor((d - 1)/2);
//        System.out.println("t = " + t);

        int n = matrix.getColumnH();

        vectors();

        if (foundedD % 2 == 0) {
            r = (foundedD - 2) / 2; //s = r + 1
        }
        else {
            r = (foundedD - 1) / 2;
        }
//        System.out.println("Количество исправляемых ошибок: " + r);


        for (int i = 1; i < Math.pow(2, matrix.getN()); i++) {
            String binary = Integer.toBinaryString(i);
            while (binary.length() != matrix.getN()) {
                binary = "0" + binary;
            }

            char[] chars = binary.toCharArray();

            int[] nums = new int[matrix.getN()];
            for (int j = 0; j < matrix.getN(); j++) {
                nums[j] = Integer.parseInt(String.valueOf(chars[j]));
            }
            int onesCount = 0;
            for (int num : nums) {
                if (num == 1) {
                    onesCount++;
                }
            }
            if (onesCount <= r) {
                vectors.add(nums);
//                System.out.println(Arrays.toString(nums));
            }
        }

        int [][] vMatr = new int[vectors.size()][vectors.get(0).length];

        for (int i = 0; i < vectors.size(); i++) {
            vMatr[i] = vectors.get(i);
//            System.out.println(Arrays.toString(vMatr[i]));
        }


        int [][] sMatr = new int[vectors.size()][matrix.getRowH()];

        int[][] vT = new int[n][1];

        // Получаем матрицу с синдромами
        for (int i = 0; i < vectors.size(); i++) { // Для каждого массива, хранящего вектор
            for (int j = 0; j < n; j++) // Превращаем вектор в колонку
                vT[j][0] = vMatr[i][j];


            int[][] matrixH = matrix.getMatrixH();

            int[] res = new int[matrixH.length];

            for (int c = 0; c < matrixH.length; c++) { // Умножаем вектор в форме колонки на матрицу H
                for (int k = 0; k < vT.length; k++) {
                    res[c] += matrixH[c][k] * vT[k][0];
                }
                res[c] = res[c] % 2;
            }

            for (int c = 0; c < matrix.getRowH(); c++)
                sMatr[i][c] = res[c];
        }

//        System.out.println("Вектора: \n");
//        matrixPrint(vMatr);
//        System.out.println("\nСиндромы: \n");
//        matrixPrint(sMatr);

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
//        System.out.println("Номер синдрома в таблице = " + syndromeNumber ); // Счет номеров синдромов идет с 0!!!!!

        // Исправляем ошибку в сообщении
        if (syndromeNumber != -1) {
            for (int i = 0; i < vMatr[0].length; i++)
                origEncodedMessageArr[i] = (origEncodedMessageArr[i] + vMatr[syndromeNumber][i]) % 2;

            System.out.print("Исправленное сообщение: ");

            int[] decodedMessageArr = new int[matrix.getRowP()];
            for (int i = 0; i < matrix.getRowP(); i++) {
                decodedMessageArr[i] = origEncodedMessageArr[i];
                System.out.print(decodedMessageArr[i]);
            }
        }
        else {
            System.out.println("Сообщение не может быть исправлено, т.к. в нем допущено больше " + r + " ошибок");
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


    public void vectors() {
        for (int i = 0; i < Math.pow(2, matrix.getK()); i++) {
            String binary = Integer.toBinaryString(i);
            while(binary.length() != matrix.getK()) {
                binary = "0" + binary;
            }

            char[] chars = binary.toCharArray();

            int[] nums = new int[matrix.getK()];
            for (int j = 0; j < matrix.getK(); j++) {
                nums[j] = Integer.parseInt(String.valueOf(chars[j]));
            }


            int[] newVector = new Coding(nums, matrix).getEncodedMessageArr();


            for (int[] probablyVector : probablyVectors) {
                int diffInPos = 0;
                for (int k = 0; k < probablyVector.length; k++) {
                    if (probablyVector[k] != newVector[k]) {
                        diffInPos++;
                    }
                }
                if (diffInPos < foundedD) {
                    foundedD = diffInPos;
                }
            }


            probablyVectors.add(newVector);

            //Будем искать d

        }
//        System.out.println("Векторов: " + probablyVectors.size()); //65536 unikal'nix vectorov
//        System.out.println("d = " + foundedD);
    }
}
