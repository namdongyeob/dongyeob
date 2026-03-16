package chapter1.array;

public class Main {
    public static void main(String[] args) {
        //모험가 명단을   관리 하는법
        String name = "아라비아";
        String names = "나도모름";
        //....

        String[] adventurerList = {"아라비아", "나도모름"};

        //배열선언
       // int[] arr;

        //배열 길이 할당
       // arr = new int[5];
        //[] [] [] [] []  []

        //배열 선언과 길이 동시에 할당
        //int [] arr = new int[5];
        // arr = [] [] [] [] []

        //배열 선언과 동시에 배열의 요소 할당
        int [] arr = {10,20,30,40,50};
        // [10] [20] [30] [40] [50]

        //  배열의 길이
        int arrLength = arr.length;
        System.out.println("arrLength = " + arrLength);

        //문자열 배열 선언
        String[] strArr = new String[5];

        //논리형 배열 선언
        Boolean[] booleanArr = new  Boolean[3];

        for (int a : arr) {
            System.out.println("값:" + a);

            Boolean [][] board = new Boolean[2][2];
            //[] []
            //[] []
        }
    }
}
