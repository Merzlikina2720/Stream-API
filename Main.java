public class Main {
    public static void main(String[] args) {

        Calculator calc = Calculator.instance.get();

        // Выполняем арифметические операции
        int a = calc.plus.apply(1, 2);      // 1 + 2 = 3
        int b = calc.minus.apply(1, 1);       // 1 - 1 = 0

        /* int c = calc.devide.apply(a, b);
         * Причина ошибки:
         * - Значение 'b' равно 0 (результат вычитания 1 - 1).
         * - Попытка выполнить деление приводит к выбросу исключения:
         *   ArithmeticException:
         * Способ решения:
         * Проверить делитель на равенство нулю ДО выполнения операции.
         */

        // Решение: предварительная проверка делителя на ноль
        if (b != 0) {
            int c = calc.devide.apply(a, b);
            calc.println.accept(c);  // Если бы b не равно 0, вывели бы результат
        } else {
            System.out.println("Ошибка: деление на ноль!");
        }

        // Дополнительные примеры использования калькулятора
        calc.println.accept(calc.pow.apply(4));  // 16
        calc.println.accept(calc.abs.apply(-8));     // 8
        calc.println.accept(calc.multiply.apply(2,6));   // 12
        calc.println.accept(calc.devide.apply(12,3));  //  4

        boolean isPos = calc.isPositive.test(15);
        System.out.println(isPos ? "15 — положительное" : "15 — отрицательное");  // 15 — положительное

        isPos = calc.isPositive.test(-3);
        System.out.println(isPos ? "-3 — положительное" : "-3 — отрицательное");  // -3 — отрицательное

        calc.println.accept(calc.devide.apply(12,0));   // Деление на ноль невозможно
    }
}