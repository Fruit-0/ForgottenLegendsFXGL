package forgotten.legends;

import com.almasb.fxgl.dsl.FXGL;
import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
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
import javafx.util.Duration;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

/**
 * 开场剧情控制器
 * 显示游戏的剧情介绍，可跳过
 */
public class OpeningStoryController {

    private StackPane root;
    private Timeline storyTimeline;
    private int currentStoryIndex = 0;
    private MainMenuController mainMenuController;

    private final String[] storyTexts = {
        "在遥远的过去，这片大陆曾被强大的魔法所笼罩...",
        "英雄们用生命守护着世界的和平...",
        "然而，随着时间的流逝，那些传说逐渐被人遗忘...",
        "直到那一天，黑暗再次降临...",
        "而你，是唯一能够唤醒那些遗忘传说的人...",
        "你的旅程，即将开始..."
    };

    private Label storyLabel;

    public OpeningStoryController(MainMenuController mainMenu) {
        this.mainMenuController = mainMenu;
        createUI();
        startStoryAnimation();
    }

    private void createUI() {
        // 创建渐变背景
        StackPane backgroundPane = new StackPane();
        backgroundPane.setPrefWidth(FXGL.getAppWidth());
        backgroundPane.setPrefHeight(FXGL.getAppHeight());
        LinearGradient gradient = new LinearGradient(
            0, 0, 0, 1, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#0f0c29")),
            new Stop(0.5, Color.web("#302b63")),
            new Stop(1, Color.web("#24243e"))
        );
        backgroundPane.setBackground(new Background(new BackgroundFill(gradient, CornerRadii.EMPTY, Insets.EMPTY)));

        // 创建剧情文本标签
        storyLabel = new Label("");
        storyLabel.setFont(Font.font("Microsoft YaHei", FontWeight.NORMAL, 24));
        storyLabel.setTextFill(Color.WHITE);
        storyLabel.setWrapText(true);
        storyLabel.setMaxWidth(600);
        storyLabel.setAlignment(Pos.CENTER);
        storyLabel.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.5), 5, 0, 0, 0);");

        // 创建跳过按钮
        Button skipButton = createSkipButton("跳过剧情");
        skipButton.setOnAction(e -> skipStory());

        // 创建提示标签
        Label hintLabel = new Label("按 ESC 或点击按钮跳过");
        hintLabel.setFont(Font.font("Microsoft YaHei", FontWeight.NORMAL, 12));
        hintLabel.setTextFill(Color.GRAY);

        // 创建布局
        VBox contentBox = new VBox(30);
        contentBox.setAlignment(Pos.CENTER);
        contentBox.getChildren().addAll(storyLabel, skipButton, hintLabel);

        root = new StackPane();
        root.getChildren().addAll(backgroundPane, contentBox);
        root.setAlignment(Pos.CENTER);

        // ESC键跳过 - 使用一次性触发
        skipButton.setOnAction(e -> skipStory());
    }

    private void startStoryAnimation() {
        currentStoryIndex = 0;
        storyTimeline = new Timeline();

        for (int i = 0; i < storyTexts.length; i++) {
            KeyFrame frame = new KeyFrame(Duration.seconds(i * 4), e -> showNextStoryText());
            storyTimeline.getKeyFrames().add(frame);
        }

        storyTimeline.setOnFinished(e -> skipStory());
        storyTimeline.play();
    }

    private void showNextStoryText() {
        if (currentStoryIndex < storyTexts.length) {
            FadeTransition fadeOut = new FadeTransition(Duration.millis(500), storyLabel);
            fadeOut.setFromValue(1.0);
            fadeOut.setToValue(0.0);
            fadeOut.setOnFinished(e -> {
                storyLabel.setText(storyTexts[currentStoryIndex]);
                currentStoryIndex++;
                FadeTransition fadeIn = new FadeTransition(Duration.millis(500), storyLabel);
                fadeIn.setFromValue(0.0);
                fadeIn.setToValue(1.0);
                fadeIn.play();
            });
            fadeOut.play();
        }
    }

    private void skipStory() {
        if (storyTimeline != null) {
            storyTimeline.stop();
        }
        // 移除剧情界面，显示游戏场景
        FXGL.getGameScene().removeUINode(root);
        showGameScene();
    }

    private void showGameScene() {
        GameSceneController gameController = new GameSceneController(mainMenuController);
        FXGL.getGameScene().addUINode(gameController.getRoot());
    }

    public StackPane getRoot() {
        return root;
    }

    private Button createSkipButton(String text) {
        Button button = new Button(text);
        button.setFont(Font.font("Microsoft YaHei", FontWeight.NORMAL, 14));
        button.setMinWidth(120);
        button.setMinHeight(35);
        button.setStyle(
            "-fx-background-color: transparent; " +
            "-fx-border-color: rgba(255,255,255,0.5); " +
            "-fx-border-width: 1; " +
            "-fx-border-radius: 5; " +
            "-fx-text-fill: white; " +
            "-fx-cursor: hand;"
        );

        button.setOnMouseEntered(e -> {
            button.setStyle(
                "-fx-background-color: rgba(255,255,255,0.2); " +
                "-fx-border-color: rgba(255,255,255,0.8); " +
                "-fx-border-width: 1; " +
                "-fx-border-radius: 5; " +
                "-fx-text-fill: white; " +
                "-fx-cursor: hand;"
            );
        });

        button.setOnMouseExited(e -> {
            button.setStyle(
                "-fx-background-color: transparent; " +
                "-fx-border-color: rgba(255,255,255,0.5); " +
                "-fx-border-width: 1; " +
                "-fx-border-radius: 5; " +
                "-fx-text-fill: white; " +
                "-fx-cursor: hand;"
            );
        });

        return button;
    }
}