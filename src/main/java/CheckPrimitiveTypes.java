public class CheckPrimitiveTypes {

    public static void main(String[] args) {
        // 0) применить несколько арифметических операций ( + , -, * , /) над двумя примитивами типа int
        System.out.println(5 + 3);
        System.out.println(5 - 3);
        System.out.println(5 * 3);
        System.out.println(5 / 3);
        System.out.println(5 % 3);

        // 1) применить несколько арифметических операций над int и double в одном выражении
        System.out.println(5.2 + 3);
        System.out.println(5.2 - 3);
        System.out.println(5.2 * 3);
        System.out.println(5.2 / 3);

        // 2) применить несколько логических операций ( < , >, >=, <= )
        System.out.println(5 < 3);
        System.out.println(5 > 3);
        System.out.println(5 >= 3);
        System.out.println(5 <= 3);

        // 4) получить Переполнение (Overflow) при арифметической операции
        float largeNumber = 3.4e38f;
        float result = largeNumber * 2; // Результатом будет Float.POSITIVE_INFINITY
        System.out.println("Результат переполнения float: " + result);

        double largeDouble = 0.8e308;
        double doubleResult = largeDouble * 23; // Результатом будет Double.POSITIVE_INFINITY
        System.out.println("Результат переполнения double: " + doubleResult);
    }
}
