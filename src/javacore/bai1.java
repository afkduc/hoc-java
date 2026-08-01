package javacore;

import java.util.Scanner;

public class bai1 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("Student name: ");
		String studentName = scanner.nextLine();

		System.out.println("Student score: : ");
		int studentScore = scanner.nextInt();

		System.out.println("Student name: " + studentName + "\nStudent score: " + studentScore);

		scanner.close();

	}
}
