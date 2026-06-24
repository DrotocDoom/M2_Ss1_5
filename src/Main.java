import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Cân nặng: ");
        float weight = scanner.nextFloat();
        System.out.print("Chiều Cao: ");
        float height = scanner.nextFloat();
        float bmi = weight / (height * height);
        System.out.println("Chỉ số BMI: " + bmi);
    }
}
