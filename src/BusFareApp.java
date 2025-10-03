import java.util.Scanner;
public class BusFareApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FareCalculator calc = new FareCalculator();

        System.out.println("********************");
        System.out.println("**** バス料金計算アプリ ****");
        System.out.println("********************");

        // 年齢と距離を入力
        System.out.print("年齢を入力してください: ");
        int age = sc.nextInt();

        System.out.print("距離 (km) を入力してください: ");
        double distance = sc.nextDouble();

        // 計算メソッド呼び出し
        calc.calculateFare(age, distance);

        sc.close();
    }
}
