package com.example.fenwick;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        FenwickTree ft = new FenwickTree();

        System.out.println("FenwickTree - команды: build, update, prefix, range, print, exit");

        while (true) {
            System.out.print("> ");
            String cmd = sc.next();
            try {
                switch (cmd) {
                    case "build":
                        System.out.println("Введите число n и n чисел (через пробел):");
                        int n = sc.nextInt();
                        int[] arr = new int[n];
                        for (int i = 0; i < n; i++)
                            arr[i] = sc.nextInt();
                        ft.build(arr);
                        System.out.println("Дерево Фенвика успешно построено для n = " + n);
                        break;
                    case "update":
                        System.out.println("Введите index и delta (0-based index):");
                        int idx = sc.nextInt();
                        int delta = sc.nextInt();
                        ft.update(idx, delta);
                        System.out.println("Обновлено: index = " + idx + ", delta = " + delta);
                        break;
                    case "prefixSum":
                        System.out.println("Введите index (0-based):");
                        int p = sc.nextInt();
                        System.out.println("prefixSum(" + p + ") = " + ft.prefixSum(p));
                        break;
                    case "rangeSum":
                        System.out.println("Введите left и right (0-based):");
                        int l = sc.nextInt();
                        int r = sc.nextInt();
                        System.out.println("rangeSum(" + l + ", " + r + ") = " + ft.rangeSum(l, r));
                        break;
                    case "print":
                        ft.printTree();
                        break;
                    case "exit":
                        System.out.println("Выполнение программы завершено");
                        sc.close();
                        return;
                    default:
                        System.out.println("Неизвестная команда: " + cmd);
                }
            } catch (Exception ex) {
                System.out.println("Ошибка: " + ex.getMessage());
            }
        }
    }
}