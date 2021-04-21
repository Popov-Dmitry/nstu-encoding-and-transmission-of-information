package com.github.Popov_Dmitry.nstu.eatoi;

public class Coding {

    int[] encodedMessageArr;

    public Coding(int[] messageArr, Matrix matrix)
    {
        int[][] matrixP = matrix.getMatrixP();

        encodedMessageArr = new int[matrix.getColumnP()];

            for (int i = 0; i < matrix.getColumnP(); i++) {
                for (int j = 0; j < matrix.getRowP(); j++) {

                    encodedMessageArr[i] += messageArr[j] * matrixP[j][i];

                }
                encodedMessageArr[i] = encodedMessageArr[i] % 2;
            }

       }

    public int[] getEncodedMessageArr() { return encodedMessageArr; }

    public void printEncodedMessageArr() {
        System.out.print("Закодированное сообщение: ");
        for (int j : encodedMessageArr) {
            System.out.print(j);
        }
        System.out.println();
        System.out.println();
    }
}
