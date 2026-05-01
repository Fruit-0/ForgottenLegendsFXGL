package forgotten.legends;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.geometry.Pos;

/**
 * 消息弹窗组件
 * 显示消息和确认按钮
 */
public class MessagePopup extends StackPane {

    private Label messageLabel;
    private Runnable callback;

    public MessagePopup() {
        // 创建背景遮罩
        Rectangle overlay = new Rectangle(500, 250);
        overlay.setFill(Color.rgb(30, 30, 50, 0.95));
        overlay.setStroke(Color.rgb(74, 144, 217));
        overlay.setStrokeWidth(2);
        overlay.setArcWidth(10);
        overlay.setArcHeight(10);

        // 创建消息标签
        messageLabel = new Label("");
        messageLabel.setFont(Font.font("Microsoft YaHei", FontWeight.NORMAL, 16));
        messageLabel.setTextFill(Color.WHITE);
        messageLabel.setWrapText(true);
        messageLabel.setMaxWidth(400);
        messageLabel.setAlignment(Pos.CENTER);

        // 创建确认按钮
        Button confirmButton = new Button("确认");
        confirmButton.setFont(Font.font("Microsoft YaHei", FontWeight.NORMAL, 14));
        confirmButton.setMinWidth(80);
        confirmButton.setMinHeight(30);
        confirmButton.setStyle(
            "-fx-background-color: #4a90d9; -fx-border-color: #4a90d9; " +
            "-fx-border-width: 1; -fx-border-radius: 5; " +
            "-fx-text-fill: white; -fx-cursor: hand;"
        );

        confirmButton.setOnAction(e -> {
            setVisible(false);
            if (callback != null) {
                callback.run();
            }
        });

        VBox contentBox = new VBox(25);
        contentBox.setAlignment(Pos.CENTER);
        contentBox.getChildren().addAll(messageLabel, confirmButton);

        StackPane popupContent = new StackPane();
        popupContent.getChildren().addAll(overlay, contentBox);
        popupContent.setAlignment(Pos.CENTER);

        getChildren().add(popupContent);
        setAlignment(Pos.CENTER);
        setVisible(false);
    }

    public void show(String message) {
        show(message, null);
    }

    public void show(String message, Runnable callback) {
        this.messageLabel.setText(message);
        this.callback = callback;
        setVisible(true);
    }
}