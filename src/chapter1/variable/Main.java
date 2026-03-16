package chapter1.variable;

public class Main {

    public static void main(String[] args) {

        // [자료형] [변수이름];
        // 정수형
        int a;
        a = 1;
        a = 2;
        System.out.println("a = " + a);

        // 논리형
boolean booleanBox = true;
booleanBox = false;
        System.out.println("booleanBox = " + booleanBox);

        // 문자형
        char charBox =  'a';
        charBox = 'b';
        System.out.println("charBox = " + charBox);

        // 큰 정수형
        long longBox = 1;
        longBox = 2;
        System.out.println("longBox = " + longBox);

        //실수형
        float floatBox = 0.12345678f;
        System.out.println("floatBox = " + floatBox);

        double doubleBox = 0.1234567890;
        System.out.println("doubleBox = " + doubleBox);

        //캐스팅(Casting
        //다운캐스팅: 큰 데이터 -> 작은상자
        double bigBox = 10.123;
        int smallBox = (int) bigBox;
        System.out.println("smallBox = " + smallBox);
        //업캐스팅: 작은 데이터 -> 큰상자
        int smallBox2 = 10;
        double bigBox2 = smallBox;
        System.out.println("bigBox2 = " + bigBox2);

        //문자열 데이터
        char a1 = 'a';
        String str = "안녕하세요!";
        System.out.println("str = " + str);
        //정수혈
        int a2 = 1;
        long a3 = 1;
        System.out.println("a2 = " + a2);
        // 논리형
        boolean b1 = true;
        System.out.println("b1 = " + b1);

    }
}
