package forgotten.legends;

import com.almasb.fxgl.dsl.FXGL;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.Stop;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

/**
 * 游戏场景控制器
 * 玩家进行游戏的主要场景
 */
public class GameSceneController {

    private StackPane root;
    private MainMenuController mainMenuController;

    public GameSceneController(MainMenuController mainMenu) {
        this.mainMenuController = mainMenu;
        createUI();
    }

    private void createUI() {
        // 创建渐变背景
        StackPane backgroundPane = new StackPane();
        backgroundPane.setPrefWidth(FXGL.getAppWidth());
        backgroundPane.setPrefHeight(FXGL.getAppHeight());
        LinearGradient gradient = new LinearGradient(
            0, 0, 0, 1, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#1a472a")),
            new Stop(1, Color.web("#2d5a27"))
        );
        backgroundPane.setBackground(new Background(new BackgroundFill(gradient, CornerRadii.EMPTY, Insets.EMPTY)));

        // 创建欢迎文本
        Label welcomeLabel = new Label("欢迎来到遗忘传说的世界");
        welcomeLabel.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 28));
        welcomeLabel.setTextFill(Color.WHITE);
        welcomeLabel.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.5), 5, 0, 0, 0);");

        Label statusLabel = new Label("游戏场景 - 待实现完整游戏逻辑");
        statusLabel.setFont(Font.font("Microsoft YaHei", FontWeight.NORMAL, 14));
        statusLabel.setTextFill(Color.LIGHTGRAY);

        Label hintLabel = new Label("点击按钮返回主菜单");
        hintLabel.setFont(Font.font("Microsoft YaHei", FontWeight.NORMAL, 12));
        hintLabel.setTextFill(Color.GRAY);

        // 创建返回按钮
        Button backButton = new Button("返回主菜单");
        backButton.setFont(Font.font("Microsoft YaHei", FontWeight.NORMAL, 14));
        backButton.setMinWidth(120);
        backButton.setMinHeight(35);
        backButton.setStyle(
            "-fx-background-color: transparent; -fx-border-color: #4a90d9; " +
            "-fx-border-width: 2; -fx-border-radius: 5; -fx-text-fill: white; -fx-cursor: hand;"
        );
        backButton.setOnMouseEntered(e -> backButton.setStyle(
            "-fx-background-color: #4a90d9; -fx-border-color: #4a90d9; " +
            "-fx-border-width: 2; -fx-border-radius: 5; -fx-text-fill: white; -fx-cursor: hand;"
        ));
        backButton.setOnMouseExited(e -> backButton.setStyle(
            "-fx-background-color: transparent; -fx-border-color: #4a90d9; " +
            "-fx-border-width: 2; -fx-border-radius: 5; -fx-text-fill: white; -fx-cursor: hand;"
        ));
        backButton.setOnAction(e -> returnToMainMenu());

        VBox contentBox = new VBox(25);
        contentBox.setAlignment(Pos.CENTER);
        contentBox.getChildren().addAll(welcomeLabel, statusLabel, hintLabel, backButton);

        root = new StackPane();
        root.getChildren().addAll(backgroundPane, contentBox);
        root.setAlignment(Pos.CENTER);
    }

    private void returnToMainMenu() {
        FXGL.getGameScene().removeUINode(root);
        mainMenuController.showMainMenu();
    }

    public StackPane getRoot() {
        return root;
    }
}