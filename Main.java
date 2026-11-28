import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // Математические операции
        Operation addition = (a, b) -> a + b;
        Operation subtraction = (a, b) -> a - b;
        Operation multiplication = (a, b) -> a * b;
        Operation division = (a, b) -> a / b;

        System.out.println("Сложение: " + addition.apply(10, 5));
        System.out.println("Вычитание: " + subtraction.apply(10, 5));
        System.out.println("Умножение: " + multiplication.apply(10, 5));
        System.out.println("Деление: " + division.apply(10, 5));

        // Работа со списком чисел
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);

        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());

        List<Integer> doubledNumbers = evenNumbers.stream()
                .map(n -> n * 2)
                .collect(Collectors.toList());

        System.out.println("Четные числа: " + evenNumbers);
        System.out.println("Четные числа, умноженные на 2: " + doubledNumbers);

        // Работа со строками
        StringProcessor processor = new StringProcessor();
        String text = " Hello, World! ";

        String upper = processor.processString(text, str -> str.toUpperCase());
        String lower = processor.processString(text, str -> str.toLowerCase());
        String trimmed = processor.processString(text, str -> str.trim());
        String reversed = processor.processString(text,
                str -> new StringBuilder(str).reverse().toString());

        System.out.println("Верхний регистр: " + upper);
        System.out.println("Нижний регистр: " + lower);
        System.out.println("Без пробелов по краям: '" + trimmed + "'");
        System.out.println("Перевернутая строка: " + reversed);
    }
}
