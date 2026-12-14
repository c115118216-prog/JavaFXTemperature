package mis.javafxbmi;

public class Temperature {
    private double celsius;

    // 設定攝氏溫度
    public void setCelsius(double c) {
        this.celsius = c;
    }

    // 換算華氏溫度：華氏 = 攝氏 × 9 ÷ 5 + 32
    public double toFahrenheit() {
        return celsius * 9.0 / 5.0 + 32.0;
    }

    // 判斷體感
    public String suggest() {
        if (celsius < 15) {
            return "冷";
        } else if (celsius <= 27) {
            return "舒適";
        } else {
            return "熱";
        }
    }
}