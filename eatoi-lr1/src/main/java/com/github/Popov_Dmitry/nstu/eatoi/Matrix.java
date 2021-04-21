package com.github.Popov_Dmitry.nstu.eatoi;

public class Matrix {

    private int[][] matrixP;
    private int[][] matrixH;

    private int rowH;
    private int columnH;
   private int rowP;
   private int columnP;
   private int k;
   private int n;

   public Matrix(int k, int n) {

       this.k = k;
       this.n = n;
       rowP = k;
       columnP = columnH = n;
       rowH = n - k;

       matrixP = new int[rowP][columnP]; // k = 16, n = 21
       matrixH = new int[rowH][columnH]; // k = 16, n = 21

       // Заполняем в матрице P единичную часть k x k
       for (int i = 0; i < k; i++)
           for (int j = 0; j < k; j++)
               if (i == j) {
                   matrixP[i][j]=1;
               break;
               }
   }

   public void fillingTheMatrixH() {
       // Транспонируем матрицу Q в матрицу H [n-k][k]
       for (int i = 0; i < rowH; i++) {
           for (int j = 0; j < rowP; j++) {
               matrixH[i][j] = matrixP[j][i+rowP];
           }
       }

       for (int i = 0; i < rowH; i++)
           for (int j = rowP; j < columnH; j++)
               if ((i+rowP) == j)
                   matrixH[i][j] = 1;

   }

    public int getRowP() {
        return rowP;
    }

    public int getColumnP() {
        return columnP;
    }

    public int[][] getMatrixP() {
        return matrixP;
    }

    public int[][] getMatrixH() {
        return matrixH;
    }

    public int getColumnH() {
        return columnH;
    }

    public int getRowH() {
        return rowH;
    }

    public void setMatrixEll(int newEll, int i, int j) {
       matrixP[i][j+rowP] = newEll;
    }

    public void matrixPrint () {
        for (int i = 0; i < rowH; i++) {
            for (int j = 0; j < columnH; j++) {
                System.out.print(matrixH[i][j] + "\t"); //вывод элементов массива
            }
            System.out.println();
        }

        System.out.println();
    }

    public int getK() {
        return k;
    }

    public int getN() {
        return n;
    }
}
