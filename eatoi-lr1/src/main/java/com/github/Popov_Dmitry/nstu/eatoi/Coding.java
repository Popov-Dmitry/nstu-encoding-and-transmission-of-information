package com.github.Popov_Dmitry.nstu.eatoi;

public class Coding {

    public Coding(int[] messageArr, Matrix matrix)
    {
        int[][] matrixP = matrix.getMatrixP();

        int[] encodedMessageArr = new int[matrix.getColumnP()];

            for (int i = 0; i < matrix.getColumnP(); i++) {
                for (int j = 0; j < matrix.getRowP(); j++) {

                    encodedMessageArr[i] += messageArr[j] * matrixP[j][i];

                }
                encodedMessageArr[i] = encodedMessageArr[i] % 2;
            }


            for (int i = 0; i < matrix.getColumnP(); i++) {
                System.out.print(encodedMessageArr[i]);
            }
            System.out.println();


       }

}
