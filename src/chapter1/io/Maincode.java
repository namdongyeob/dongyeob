package chapter1.io;

import java.util.Scanner;

public class Maincode {
    public static void main(String[] args) {
        //입력 받기
        Scanner scanner = new Scanner(System.in);

        //사용자로부터 이름을 받기
        System.out.print("이름을 입력하세요: ");
        String name = scanner.nextLine();
        //사용자로부터 나이를 입력 받기
        System.out.print("나이를 입력하세요: ");
        int age = scanner.nextInt();
        System.out.println("name = " + name);
        System.out.println("age = " + age);
        //


    }
}
