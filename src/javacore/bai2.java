package javacore;

import java.util.Scanner;

public class bai2 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("Chiều dài: ");
		int dai = scanner.nextInt();

		System.out.println("Chiều rộng: ");
		int rong = scanner.nextInt();

		int chuvi = (dai + rong) * 2;
		int dientich = dai * rong;
		int canhMin = Math.min(dai, rong);

		System.out.println("Chu vi hcn: " + chuvi + "\nDiện tích hcn: " + dientich + "\nCạnh nhỏ nhất: " + canhMin);

		scanner.close();

	}
}
