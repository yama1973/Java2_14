// バス料金計算クラス
class FareCalculator {
    void calculateFare(int age, double distance) {
        double fare = distance * 100; // 基本料金：1kmあたり100円

        // 条件分岐による割引・無料判定
        if (age < 6) {
            fare = 0;  // 6歳未満は無料
        } else if (age < 12) {
            fare = fare / 2;  // 12歳未満は半額
        } else if (age >= 65) {
            fare = fare - 150; // 65歳以上は150円引き
            if (fare < 0) fare = 0; // マイナスなら0円に補正
        }

        System.out.println("バス料金は " + (int)fare + " 円です。");
    }
}