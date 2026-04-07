package com.gmail.tumenbaevaj;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //0) Арифметические операции ( + , -, * , /) над int
        int a = 19;
        int b = 6;

        System.out.println("0) Арифметические операции над int:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println();

        // 1) Арифметические операции над int и double в одном выражении
        double c = 1.5;
        double result = (a + b) * c - 4.0 / 2 + b;

        System.out.println("1) Арифметические операции над int и double:");
        System.out.println("c = " + c);
        System.out.println("result = (a + b) * c - 4.0 / 2 + b = " + result);
        System.out.println();

        // 2) Логические операции ( < , >, >=, <= )
        System.out.println("2) Логические операции:");
        System.out.println("a < b  = " + (a < b));
        System.out.println("a > b  = " + (a > b));
        System.out.println("a >= b = " + (a >= b));
        System.out.println("a <= b = " + (a <= b));
        System.out.println();

/*         3) Диапазоны float и double
        System.out.println("3) Диапазоны типов с плавающей точкой:");
        System.out.println("Float.MIN_VALUE  = " + Float.MIN_VALUE);
        System.out.println("Float.MAX_VALUE  = " + Float.MAX_VALUE);
        System.out.println("Double.MIN_VALUE = " + Double.MIN_VALUE);
        System.out.println("Double.MAX_VALUE = " + Double.MAX_VALUE);
        System.out.println();*/

        // 4) Переполнение
        System.out.println("4) Переполнение:");
        int maxInt = Integer.MAX_VALUE;
        System.out.println("Integer.MAX_VALUE = " + maxInt);
        System.out.println("Integer.MAX_VALUE + 1 = " + (maxInt + 1));
    }
}