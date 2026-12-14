package java_concepts.programs;

import java.util.Scanner;

public class StockTrading {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        int n  = sc.nextInt();
//        int[] stocks = new int[n];
//         7 1 5 3 6 4
//        for(int i=0;i<n;i++) stocks[i] = sc.nextInt();
//        StockMarket(n,stocks);

        int[] stocks = {7,1,5,3,6,4};

        singleTranascation(6,stocks);
        unlimitedTrac(6,stocks);
        singleTranascation(5, new int[]{5, 4, 3, 2, 1});
        unlimitedTrac(5, new int[]{5, 4, 3, 2, 1});
        singleTranascation(1 , new int[]{10});
        unlimitedTrac(1 , new int[]{10});


    }

    public static void singleTranascation(int n , int[] stocks){
        int minStock = stocks[0];
        int minIndex = -1;
        int maxProfit = 0;
        int maxIndex = -1;

        for(int i=1;i<n;i++){

            int presentStock = stocks[i];
            if(minStock > presentStock){
                minStock = presentStock;
                minIndex = i+1;
            }


            if(presentStock-minStock > maxProfit){
                maxProfit = presentStock - minStock;
                maxIndex = i+1;
            }
        }

        if(maxProfit == 0){
            System.out.println("0 -1 -1");
            return;
        }
        System.out.println(maxProfit + " "+minIndex+" "+maxIndex);
    }


    public static void unlimitedTrac(int n ,int[] stocks){
        int maxProfit = 0;
        int previousStock = stocks[0];

        for(int i=1;i<n;i++){
            int presentStock = stocks[i];
            if(previousStock < presentStock){
                maxProfit += presentStock - previousStock;
            }
            previousStock = presentStock;
        }

        System.out.println(maxProfit);
    }

}

