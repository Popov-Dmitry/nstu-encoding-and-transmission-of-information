package com.github.Popov_Dmitry.nstu.eatoi;

public class Decoding {

    int[] encodedMessageArr;
    int[][] matrixH;

    public Decoding(int[] encodedMessageArr, Matrix matrix) { // (21,16,10)
        this.encodedMessageArr = encodedMessageArr;
        matrixH = matrix.getMatrixH();

        int[][] encodedMessageT = new int [encodedMessageArr.length][1];
        for (int i=0; i<encodedMessageArr.length; i++)
            encodedMessageT[i][0] = encodedMessageArr[i];

        int[] s = new int[matrixH.length];

        for (int i = 0; i < matrixH.length; i++) {
            for (int k = 0; k < encodedMessageT.length; k++) {
                s[i] += matrixH[i][k] * encodedMessageT[k][0];
            }
            s[i] = s[i] % 2;
        }

        System.out.print("S(x) = ");
        for (int j : s) {
            System.out.print(j);
        }

        boolean isZeroSyndrome = true;

        for (int i : s) {
            if (s[i] != 0) {
                isZeroSyndrome = false;
                break;
            }
        }

        if (isZeroSyndrome) {
            System.out.println(" = 0");
            System.out.println("Сообщение было передано корректно");
            System.out.print("Декодированное сообщение: ");
            for (int i = 0; i < matrix.getRowP(); i++)
                System.out.print(encodedMessageArr[i]);
            System.out.println('\n');
        }
        else System.out.println("Message sent incorrectly\n");

    }
}


