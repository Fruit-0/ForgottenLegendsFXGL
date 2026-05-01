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
 * 主菜单控制器
 * 管理主菜单的UI和交互
 */
public class MainMenuController {

    private StackPane root;
    private MessagePopup popup;
    private Button continueButton;

    public MainMenuController() {
        createUI();
    }

    private void createUI() {
        // 创建渐变背景
        StackPane backgroundPane = new StackPane();
        backgroundPane.setPrefWidth(FXGL.getAppWidth());
        backgroundPane.setPrefHeight(FXGL.getAppHeight());
        LinearGradient gradient = new LinearGradient(
            0, 0, 0, 1, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#1a1a2e")),
            new Stop(1, Color.web("#16213e"))
        );
        backgroundPane.setBackground(new Background(new BackgroundFill(gradient, CornerRadii.EMPTY, Insets.EMPTY)));

        // 创建标题
        Label titleLabel = new Label("遗忘传说");
        titleLabel.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 48));
        titleLabel.setTextFill(Color.GOLD);
        titleLabel.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.8), 10, 0, 0, 0);");

        Label subtitleLabel = new Label("Forgotten Legends");
        subtitleLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 18));
        subtitleLabel.setTextFill(Color.WHITE);

        // 创建菜单按钮
        Button startButton = createMenuButton("开始游戏");
        continueButton = createMenuButton("继续游戏");
        Button settingsButton = createMenuButton("设置");
        Button aboutButton = createMenuButton("关于");
        Button exitButton = createMenuButton("退出游戏");

        // 继续游戏按钮默认隐藏
        continueButton.setVisible(false);

        // 版本标签
        Label versionLabel = new Label("v0.1.0");
        versionLabel.setFont(Font.font(12));
        versionLabel.setTextFill(Color.GRAY);

        // 创建弹窗
        popup = new MessagePopup();
        popup.setVisible(false);

        // 设置按钮事件
        startButton.setOnAction(e -> {
            System.out.println("开始游戏，进入开场剧情");
            showOpeningStory();
        });

        continueButton.setOnAction(e -> {
            popup.show("继续游戏功能待实现...");
        });

        settingsButton.setOnAction(e -> {
            System.out.println("打开设置菜单");
            showSettingsMenu();
        });

        aboutButton.setOnAction(e -> {
            popup.show("遗忘传说 - Forgotten Legends\n一个基于FXGL框架的角色扮演游戏\n版本: 0.1.0");
        });

        exitButton.setOnAction(e -> {
            popup.show("确认退出游戏吗？", () -> FXGL.getGameController().exit());
        });

        // 创建按钮容器
        VBox buttonBox = new VBox(15);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.getChildren().addAll(
            titleLabel,
            subtitleLabel,
            startButton,
            continueButton,
            settingsButton,
            aboutButton,
            exitButton,
            versionLabel
        );

        // 创建主布局
        root = new StackPane();
        root.getChildren().addAll(backgroundPane, buttonBox, popup);
        root.setAlignment(Pos.CENTER);
    }

    private void showOpeningStory() {
        // 隐藏主菜单，显示开场剧情
        root.setVisible(false);
        OpeningStoryController storyController = new OpeningStoryController(this);
        FXGL.getGameScene().addUINode(storyController.getRoot());
    }

    private void showSettingsMenu() {
        // 隐藏主菜单，显示设置菜单
        root.setVisible(false);
        SettingsController settingsController = new SettingsController(this);
        FXGL.getGameScene().addUINode(settingsController.getRoot());
    }

    public void showMainMenu() {
        root.setVisible(true);
    }

    public StackPane getRoot() {
        return root;
    }

    private Button createMenuButton(String text) {
        Button button = new Button(text);
        button.setFont(Font.font("Microsoft YaHei", FontWeight.NORMAL, 20));
        button.setMinWidth(180);
        button.setMinHeight(45);
        button.setStyle(
            "-fx-background-color: transparent; " +
            "-fx-border-color: #4a90d9; " +
            "-fx-border-width: 2; " +
            "-fx-border-radius: 5; " +
            "-fx-text-fill: white; " +
            "-fx-cursor: hand;"
        );

        button.setOnMouseEntered(e -> {
            button.setStyle(
                "-fx-background-color: #4a90d9; " +
                "-fx-border-color: #4a90d9; " +
                "-fx-border-width: 2; " +
                "-fx-border-radius: 5; " +
                "-fx-text-fill: white; " +
                "-fx-cursor: hand;"
            );
        });

        button.setOnMouseExited(e -> {
            button.setStyle(
                "-fx-background-color: transparent; " +
                "-fx-border-color: #4a90d9; " +
                "-fx-border-width: 2; " +
                "-fx-border-radius: 5; " +
                "-fx-text-fill: white; " +
                "-fx-cursor: hand;"
            );
        });

        return button;
    }
}