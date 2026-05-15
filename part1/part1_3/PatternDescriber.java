package part1.part1_3;

import java.util.Arrays;

public class PatternDescriber {

    public static String describe(Object obj) {
        return switch (obj) {
            case null -> "null-значение";
            case Integer i when i > 0 -> "положительное целое: " + i;
            case Integer i -> "целое (не положительное): " + i;
            case String s when s.isEmpty() -> "пустая строка";
            case String s -> "строка длиной " + s.length() + ": \"" + s + "\"";
            case Double d -> "число с плавающей точкой: " + d;
            case int[] arr -> "массив int[] из " + arr.length + " элементов: " + Arrays.toString(arr);
            default -> "иной объект (" + obj.getClass().getSimpleName() + "): " + obj;
        };
    }

    public static void main(String[] args) {
        Object[] samples = {
                null,
                42,
                -5,
                "",
                "Привет",
                3.14,
                new int[]{1, 2, 3},
                true
        };

        for (Object o : samples) {
            System.out.println(describe(o));
        }
    }
}
