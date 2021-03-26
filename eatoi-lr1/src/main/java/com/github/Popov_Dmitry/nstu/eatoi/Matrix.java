package com.github.Popov_Dmitry.nstu.eatoi;

public class Matrix {

    private int[][] matrixP = {
            {1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,1,0,0,0},
            {0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,1,0,0},
            {0,0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,1,0},
            {0,0,0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,1},
            {0,0,0,0,1,0,0,0,0,0,0,0,0,0,0,0,1,1,0,0,1},
            {0,0,0,0,0,1,0,0,0,0,0,0,0,0,0,0,1,0,1,0,0},
            {0,0,0,0,0,0,1,0,0,0,0,0,0,0,0,0,0,1,0,1,0},
            {0,0,0,0,0,0,0,1,0,0,0,0,0,0,0,0,0,0,1,0,1},
            {0,0,0,0,0,0,0,0,1,0,0,0,0,0,0,0,1,1,0,1,0},
            {0,0,0,0,0,0,0,0,0,1,0,0,0,0,0,0,0,1,1,0,1},
            {0,0,0,0,0,0,0,0,0,0,1,0,0,0,0,0,1,1,1,1,0},
            {0,0,0,0,0,0,0,0,0,0,0,1,0,0,0,0,0,1,1,1,1},
            {0,0,0,0,0,0,0,0,0,0,0,0,1,0,0,0,1,1,1,1,1},
            {0,0,0,0,0,0,0,0,0,0,0,0,0,1,0,0,1,0,1,1,1},
            {0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,0,1,0,0,1,1},
            {0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,1,0,0,0,1}
    };

  private int[][] matrixH = {
            {1,0,0,0,1,1,0,0,1,0,1,0,1,1,1,1,1,0,0,0,0},
            {1,1,0,0,1,0,1,0,1,1,1,1,1,0,0,0,0,1,0,0,0},
            {0,1,1,0,0,1,0,1,0,1,1,1,1,1,0,0,0,0,1,0,0},
            {0,0,1,1,0,0,1,0,1,0,1,1,1,1,1,0,0,0,0,1,0},
            {0,0,0,1,1,0,0,1,0,1,0,1,1,1,1,1,0,0,0,0,1}
    };

   private final int rowH = 5;
   private final int columnH = 21;
   private final int rowP = 16;
   private final int columnP = 21;

   public Matrix() {

     /*  for (int i = 0; i < rowP; i++) {
           for (int j = 0; j < columnP; j++) {
               System.out.print(matrixP[i][j] + "\t"); //вывод элементов массива
           }
           System.out.println();
       }

       System.out.println();*/

       /*for (int i = 0; i < rowH; i++) {
           for (int j = 0; j < columnH; j++) {
               System.out.print(matrixH[i][j] + "\t"); //вывод элементов массива
           }
           System.out.println();
       }*/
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
}
