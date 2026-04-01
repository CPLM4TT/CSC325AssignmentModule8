/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.csc325_oop_designreview_lab;

import java.util.Scanner;

/**
 *
 * @author MoaathAlrajab
 */
// TODO 13: MainClass demonstrates all OOP and SOLID principles working together
// DIP: depends on Human (abstraction), not Freshman or Senior (concrete classes)

public class MainClass {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		// TODO 5: fixed: removed duplicate std1, corrected types, cast age to short
		// TODO 7: Freshman and Senior instantiated here
		// DIP: declared as Human so MainClass doesn't depend on the concrete type
		Human std1 = new Freshman("James", (short) 20, 12);  // name, age, credits
		Human std2 = new Senior("John", (short) 30, 90);

		// TODO 12: Scanner collects GPA from user input for each student
		// GpaManager interface used for setGpa, loose coupling via abstraction (ISP + DIP)
		System.out.print("Enter GPA for " + std1.getName() + ": ");
		((GpaManager) std1).setGpa(scanner.nextDouble());

		System.out.print("Enter GPA for " + std2.getName() + ": ");
		((GpaManager) std2).setGpa(scanner.nextDouble());

		// Polymorphism: println calls the correct toString() at runtime
		// Freshman.toString() fires for std1, Senior.toString() fires for std2
		System.out.println(std1);
		System.out.println(std2);

		scanner.close();
	}
}
