package javacore;

import java.util.Scanner;

public class bai3 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("Nhập cạnh khối lập phương: ");
		int canh = scanner.nextInt();
		double thetich = Math.pow(canh, 3);

		System.out.println("Thể tích khối lập phương là: " + thetich);

		scanner.close();

	}
}
