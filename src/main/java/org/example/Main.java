package org.example;

import java.util.Scanner;

public class Main {

    public static double[] solution(double x, int n, double e) {
        double[] r = new double[4];

        double s1 = 0;
        double s2 = 0;
        double s3 = 0;

        double ZOV;

        if (n == 0) {
            // Суммы остаются нулевыми
        } else {
            ZOV = x * x * x;

            s1 += ZOV;
            if (Math.abs(ZOV) > e) {
                s2 += ZOV;
            }
            if (Math.abs(ZOV) > e / 10) {
                s3 += ZOV;
            }

            for (int k = 2; k <= n; k++) {
                ZOV = ZOV * (-x * x * x * (double)(k - 1) / k);

                s1 += ZOV;
                if (Math.abs(ZOV) > e) {
                    s2 += ZOV;
                }
                if (Math.abs(ZOV) > e / 10) {
                    s3 += ZOV;
                }
            }
        }

        r[0] = s1;
        r[1] = s2;
        r[2] = s3;
        r[3] = Math.log(1 + x * x * x);

        return r;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        double xV;
        int nV;
        double eV;

        while (true) {
            System.out.print("x (-1, 1): ");
            if (s.hasNextDouble()) {
                xV = s.nextDouble();
                if (xV > -1 && xV < 1) {
                    break;
                } else {
                    System.out.println("x должен быть в интервале (-1, 1)");
                }
            } else {
                System.out.println("Некорректный ввод для x");
                s.next();
            }
        }

        while (true) {
            System.out.print("N: ");
            if (s.hasNextInt()) {
                nV = s.nextInt();
                if (nV >= 0) {
                    break;
                } else {
                    System.out.println("N должно быть неотрицательным");
                }
            } else {
                System.out.println("Некорректный ввод для N");
                s.next();
            }
        }

        while (true) {
            System.out.print("E: ");
            if (s.hasNextDouble()) {
                eV = s.nextDouble();
                if (eV > 0) {
                    break;
                } else {
                    System.out.println("E должно быть положительным");
                }
            } else {
                System.out.println("Некорректный ввод для E");
                s.next();
            }
        }

        s.close();

        double[] res = solution(xV, nV, eV);

        System.out.printf("1) Сумма N слагаемых: %.10f%n", res[0]);
        System.out.printf("2) Сумма слагаемых > E: %.10f%n", res[1]);
        System.out.printf("3) Сумма слагаемых > E/10: %.10f%n", res[2]);
        System.out.printf("4) Math.log(1+x^3): %.10f%n", res[3]);
    }
}