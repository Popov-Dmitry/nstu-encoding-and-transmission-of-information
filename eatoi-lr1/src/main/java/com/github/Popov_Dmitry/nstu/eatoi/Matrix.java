package com.github.Popov_Dmitry.nstu.eatoi;

public class Matrix {

    private int[][] matrixP;

 /*   private int[][] matrixH = {
            {1,0,0,0,1,1,0,0,1,0,1,0,1,1,1,1,1,0,0,0,0},
            {1,1,0,0,1,0,1,0,1,1,1,1,1,0,0,0,0,1,0,0,0},
            {0,1,1,0,0,1,0,1,0,1,1,1,1,1,0,0,0,0,1,0,0},
            {0,0,1,1,0,0,1,0,1,0,1,1,1,1,1,0,0,0,0,1,0},
            {0,0,0,1,1,0,0,1,0,1,0,1,1,1,1,1,0,0,0,0,1}
    };
*/
  // private final int rowH = 5;
  // private final int columnH = 21;
   private final int rowP = 16;
   private final int columnP = 21;

   public Matrix() {

       matrixP  = new int[rowP][columnP];

       for (int i = 0; i < rowP; i++) {
           for (int j = 0; j < columnP; j++) {
               if (i == j)
                   matrixP[i][j] = 1;
               else matrixP[i][j] = 0;
           }
       }
       int i = 0;
       matrixP[i][16] = 1;
       matrixP[i][17] = 1;
       matrixP[i][18] = 0;
       matrixP[i][19] = 0;
       matrixP[i][20] = 0;
       i++;
       matrixP[i][16] = 0;
       matrixP[i][17] = 1;
       matrixP[i][18] = 1;
       matrixP[i][19] = 0;
       matrixP[i][20] = 0;
       i++; // 2
       matrixP[i][16] = 0;
       matrixP[i][17] = 0;
       matrixP[i][18] = 1;
       matrixP[i][19] = 1;
       matrixP[i][20] = 0;
       i++; //3
       matrixP[i][16] = 0;
       matrixP[i][17] = 0;
       matrixP[i][18] = 0;
       matrixP[i][19] = 1;
       matrixP[i][20] = 1;
       i++; //4
       matrixP[i][16] = 1;
       matrixP[i][17] = 1;
       matrixP[i][18] = 0;
       matrixP[i][19] = 0;
       matrixP[i][20] = 1;
       i++; //5
       matrixP[i][16] = 1;
       matrixP[i][17] = 0;
       matrixP[i][18] = 1;
       matrixP[i][19] = 0;
       matrixP[i][20] = 0;
       i++; //6
       matrixP[i][16] = 0;
       matrixP[i][17] = 1;
       matrixP[i][18] = 0;
       matrixP[i][19] = 1;
       matrixP[i][20] = 0;
       i++; //7
       matrixP[i][16] = 0;
       matrixP[i][17] = 0;
       matrixP[i][18] = 1;
       matrixP[i][19] = 0;
       matrixP[i][20] = 1;
       i++; //8
       matrixP[i][16] = 1;
       matrixP[i][17] = 1;
       matrixP[i][18] = 0;
       matrixP[i][19] = 1;
       matrixP[i][20] = 0;
       i++; //9
       matrixP[i][16] = 0;
       matrixP[i][17] = 1;
       matrixP[i][18] = 1;
       matrixP[i][19] = 0;
       matrixP[i][20] = 1;
       i++; //10
       matrixP[i][16] = 1;
       matrixP[i][17] = 1;
       matrixP[i][18] = 1;
       matrixP[i][19] = 1;
       matrixP[i][20] = 0;
       i++; //11
       matrixP[i][16] = 0;
       matrixP[i][17] = 1;
       matrixP[i][18] = 1;
       matrixP[i][19] = 1;
       matrixP[i][20] = 1;
       i++; //12
       matrixP[i][16] = 1;
       matrixP[i][17] = 1;
       matrixP[i][18] = 1;
       matrixP[i][19] = 1;
       matrixP[i][20] = 1;
       i++; //13
       matrixP[i][16] = 1;
       matrixP[i][17] = 0;
       matrixP[i][18] = 1;
       matrixP[i][19] = 1;
       matrixP[i][20] = 1;
       i++; //14
       matrixP[i][16] = 1;
       matrixP[i][17] = 0;
       matrixP[i][18] = 0;
       matrixP[i][19] = 1;
       matrixP[i][20] = 1;
       i++; //15
       matrixP[i][16] = 1;
       matrixP[i][17] = 0;
       matrixP[i][18] = 0;
       matrixP[i][19] = 0;
       matrixP[i][20] = 1;


       for (i = 0; i < rowP; i++) {
           for (int j = 0; j < columnP; j++) {
               System.out.print(matrixP[i][j] + "\t"); //вывод элементов массива
           }
           System.out.println();
       }

       System.out.println();
       System.out.println();


       /*for (i = 0; i < rowH; i++) {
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
}
