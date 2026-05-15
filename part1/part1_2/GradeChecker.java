package part1.part1_2;

public class GradeChecker {

    public static String getGradeClassic(int score) {
        String grade;
        switch (score / 10) {
            case 10:
            case 9:
                grade = "Отлично (A)";
                break;
            case 8:
                grade = "Хорошо (B)";
                break;
            case 7:
                grade = "Удовлетворительно (C)";
                break;
            case 6:
                grade = "Слабо (D)";
                break;
            default:
                grade = "Неудовлетворительно (F)";
                break;
        }
        return grade;
    }

    public static String getGradeArrow(int score) {
        return switch (score / 10) {
            case 10, 9 -> "Отлично (A)";
            case 8 -> "Хорошо (B)";
            case 7 -> "Удовлетворительно (C)";
            case 6 -> "Слабо (D)";
            default -> "Неудовлетворительно (F)";
        };
    }

    public static void main(String[] args) {
        int[] scores = {95, 85, 73, 62, 45, 100, 0};

        System.out.println("=== Классический switch ===");
        for (int s : scores) {
            System.out.println(s + " -> " + getGradeClassic(s));
        }

        System.out.println("\n=== Стрелочный switch ===");
        for (int s : scores) {
            System.out.println(s + " -> " + getGradeArrow(s));
        }
    }
}
