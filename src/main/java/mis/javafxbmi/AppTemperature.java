package mis.javafxbmi;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class AppTemperature extends Application {

    @Override
    public void start(Stage stage) {
        // 1. 建立畫面元件
        Label lblTitle = new Label("溫度換算工具");
        Label lblInput = new Label("請輸入攝氏溫度 (°C)：");
        TextField txtCelsius = new TextField();
        Button btnConvert = new Button("換算");
        Label lblResult = new Label("請輸入溫度後按換算");

        // 建立計算類別的物件
        Temperature tempCalc = new Temperature();

        // 2. 設定按鈕點擊事件
        btnConvert.setOnAction(e -> {
            try {
                // 讀取輸入並轉成數字
                double c = Double.parseDouble(txtCelsius.getText());
                
                // 交給計算類別處理
                tempCalc.setCelsius(c);
                double f = tempCalc.toFahrenheit();
                String feel = tempCalc.suggest();
                
                // 顯示結果 (格式依照題目要求：77.0 °F，舒適)
                lblResult.setText(String.format("%.1f °F，%s", f, feel));
                
            } catch (NumberFormatException ex) {
                // 輸入不是數字時的錯誤處理
                lblResult.setText("請輸入數字！");
            }
        });

        // 3. 使用 GridPane 排版
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(15);
        grid.setPadding(new Insets(25));

        grid.add(lblTitle, 0, 0, 2, 1);
        grid.add(lblInput, 0, 1);
        grid.add(txtCelsius, 1, 1);
        grid.add(btnConvert, 1, 2);
        grid.add(lblResult, 0, 3, 2, 1);

        // 4. 設定場景與載入 CSS
        Scene scene = new Scene(grid, 400, 250);
        // 載入 style.css (請確保檔案放在 resources 資料夾下)
        if (getClass().getResource("/style.css") != null) {
            scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
        }

        stage.setTitle("溫度換算");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}