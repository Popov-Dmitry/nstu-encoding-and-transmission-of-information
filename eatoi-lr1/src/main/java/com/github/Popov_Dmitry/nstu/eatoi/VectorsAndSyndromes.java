package com.github.Popov_Dmitry.nstu.eatoi;

import org.w3c.dom.ls.LSOutput;

import java.util.Arrays;

public class VectorsAndSyndromes {

    public VectorsAndSyndromes(int d, Matrix matrix, int[] originalSyndrome, int[] origEncodedMessageArr) {

        int t = (int)Math.floor((d - 1)/2);
        System.out.println("t = " + t);

        int n = matrix.getColumnH();

        // Получаем матрицу векторов
        int [][] vMatr = new int[(int)Math.pow(n,t)][n];
        int [][] sMatr = new int[(int)Math.pow(n,t)][matrix.getRowH()];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                if (i == j) {
                    vMatr[i][j] = 1;
                    break;
                }

        int[][] vT = new int[n][1];

        // Получаем матрицу с синдромами
        for (int i = 0; i < (int)Math.pow(n,t); i++) { // Для каждого массива, хранящего вектор
            for (int j=0; j < n; j++) // Превращаем вектор в колонку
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
}
