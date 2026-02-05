import java.util.function.*;

public class Calculator {
    static Supplier<Calculator> instance = Calculator::new;
    BinaryOperator<Integer> plus = (x, y) -> x + y;
    BinaryOperator<Integer> minus = (x, y) -> x - y;
    BinaryOperator<Integer> multiply = (x, y) -> x * y;

    // Операция деления с проверкой на ноль
    BinaryOperator<Integer> devide = (x, y) -> {
        if (y == 0) {
            throw new ArithmeticException("Деление на ноль невозможно");
        }
        return x / y;
    };

    UnaryOperator<Integer> pow = x -> x * x;     // квадрат числа
    UnaryOperator<Integer> abs = x -> (x >= 0) ? x : -x;    // модуль числа

    Predicate<Integer> isPositive = x -> x > 0; //проверяет, является ли число положительным
    Consumer<Integer> println = System.out::println;
}