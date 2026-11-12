package guru.qa;

public class FirstClass {

    public static void main(String[] args) {

        System.out.println("*** 0) Арифметические операции над двумя int ***");
        int x = 15;
        int y = 4;
        System.out.println("x = " + x + ", y = " + y);
        System.out.println("x + y = " + (x + y));
        System.out.println("x - y = " + (x - y));
        System.out.println("x * y = " + (x * y));
        System.out.println("x / y = " + (x / y) + " (дробная часть отбрасывается)");
        System.out.println("x % y = " + (x % y));

        System.out.println("\n*** 1) Арифметические операции над int и double в одном выражении ***");
        int a = 10;
        double b = 3.5;
        double result = (a + b) * 2 / (a - b);
        System.out.println("(" + a + " + " + b + ") * 2 / (" + a + " - " + b + ") = " + result);

        System.out.println("\n*** 2) Логические операции сравнения ***");
        int c = 20;
        int d = 15;
        System.out.println("c = " + c + ", d = " + d);
        System.out.println("c > d  : " + (c > d));
        System.out.println("c < d  : " + (c < d));
        System.out.println("c >= d : " + (c >= d));
        System.out.println("c <= d : " + (c <= d));
        System.out.println("c == d : " + (c == d));
        System.out.println("c != d : " + (c != d));

        System.out.println("\n*** 3) Диапазоны типов данных и переполнение ***");
        System.out.println("Мин. значение int: " + Integer.MIN_VALUE); // -2147483648
        System.out.println("Макс. значение int: " + Integer.MAX_VALUE); // 2147483647
        System.out.println("Макс. значение double: " + Double.MAX_VALUE);
        System.out.println("Мин. значение double: " + Double.MIN_VALUE);
        System.out.println("Макс. значение float: " + Float.MAX_VALUE);
        System.out.println("Мин. значение float: " + Float.MIN_VALUE);


        System.out.println("\n*** 4) Получение переполнения при арифметической операции ***");
        int maxInt = Integer.MAX_VALUE; // 2147483647
        System.out.println("Макс. значение int: " + maxInt);

        // Прибавляем 1 к максимальному int
        int overflowedInt = maxInt + 1;
        System.out.println("maxInt + 1 = " + overflowedInt + " (Произошло переполнение!)");

    }
}
