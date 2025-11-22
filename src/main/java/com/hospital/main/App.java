package com.hospital.main;

import com.hospital.util.MailUtil;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        System.out.println("Hospital Management System - Demo (MySQL)") ;
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1:Register Patient  2:Exit");
            System.out.print("Choose: ");
            String c = sc.nextLine().trim();
            if ("1".equals(c)) {
                System.out.print("Name: "); String name = sc.nextLine();
                System.out.print("Email: "); String email = sc.nextLine();
                System.out.println("(Registration flow is implemented in services - import project in Eclipse to use full features)") ;
            } else if ("2".equals(c)) break;
        }
        sc.close();
        System.out.println("Goodbye");
    }
}
