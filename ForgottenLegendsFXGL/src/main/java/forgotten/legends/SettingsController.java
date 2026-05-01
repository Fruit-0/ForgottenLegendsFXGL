package forgotten.legends;

import com.almasb.fxgl.dsl.FXGL;
import javafx.stage.Stage;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.StackPane;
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
 * 设置菜单控制器
 * 管理游戏的各项设置
 */
public class SettingsController {

    private StackPane root;
    private MainMenuController mainMenuController;
    private CheckBox fullscreenCheckbox;
    private Slider masterVolumeSlider;
    private Slider musicVolumeSlider;
    private Slider sfxVolumeSlider;
    private Slider brightnessSlider;

    public SettingsController(MainMenuController mainMenu) {
        this.mainMenuController = mainMenu;
        createUI();
    }

    private void createUI() {
        // 创建半透明背景
        StackPane backgroundPane = new StackPane();
        backgroundPane.setPrefWidth(FXGL.getAppWidth());
        backgroundPane.setPrefHeight(FXGL.getAppHeight());
        LinearGradient gradient = new LinearGradient(
            0, 0, 0, 1, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.rgb(20, 20, 40, 0.95)),
            new Stop(1, Color.rgb(30, 30, 60, 0.95))
        );
        backgroundPane.setBackground(new Background(new BackgroundFill(gradient, CornerRadii.EMPTY, Insets.EMPTY)));

        // 创建标题
        Label titleLabel = new Label("设置");
        titleLabel.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 36));
        titleLabel.setTextFill(Color.WHITE);

        // 显示设置
        Label displayLabel = new Label("显示设置");
        displayLabel.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 18));
        displayLabel.setTextFill(Color.LIGHTGRAY);

        fullscreenCheckbox = new CheckBox("全屏模式");
        fullscreenCheckbox.setFont(Font.font("Microsoft YaHei", FontWeight.NORMAL, 14));
        fullscreenCheckbox.setTextFill(Color.WHITE);
        fullscreenCheckbox.setSelected(getBoolSetting(ForgottenLegendsApp.KEY_FULLSCREEN, false));

        // 音量设置
        Label volumeLabel = new Label("音量设置");
        volumeLabel.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 18));
        volumeLabel.setTextFill(Color.LIGHTGRAY);

        masterVolumeSlider = createVolumeSlider(ForgottenLegendsApp.KEY_MASTER_VOLUME, 80.0);
        musicVolumeSlider = createVolumeSlider(ForgottenLegendsApp.KEY_MUSIC_VOLUME, 70.0);
        sfxVolumeSlider = createVolumeSlider(ForgottenLegendsApp.KEY_SFX_VOLUME, 80.0);

        // 亮度设置
        Label brightnessLabel = new Label("亮度设置");
        brightnessLabel.setFont(Font.font("Microsoft YaHei", FontWeight.BOLD, 18));
        brightnessLabel.setTextFill(Color.LIGHTGRAY);

        brightnessSlider = new Slider(0.5, 1.5, getDoubleSetting(ForgottenLegendsApp.KEY_BRIGHTNESS, 1.0));
        brightnessSlider.setShowTickLabels(true);
        brightnessSlider.setShowTickMarks(true);

        Label brightnessValueLabel = new Label();
        brightnessValueLabel.textProperty().bind(javafx.beans.binding.Bindings.format("%.1f", brightnessSlider.valueProperty()));

        // 按钮
        Button cancelButton = createMenuButton("取消");
        Button applyButton = createMenuButton("应用");
        Button saveButton = createMenuButton("保存");

        cancelButton.setOnAction(e -> {
            FXGL.getGameScene().removeUINode(root);
            mainMenuController.showMainMenu();
        });

        applyButton.setOnAction(e -> {
            applyAllSettings();
            ForgottenLegendsApp.saveSettingsToFile();
        });

        saveButton.setOnAction(e -> {
            applyAllSettings();
            ForgottenLegendsApp.saveSettingsToFile();
            FXGL.getGameScene().removeUINode(root);
            mainMenuController.showMainMenu();
        });

        // 设置容器
        VBox settingsBox = new VBox(12);
        settingsBox.setAlignment(Pos.CENTER_LEFT);
        settingsBox.setMaxWidth(350);
        settingsBox.getChildren().addAll(
            displayLabel, fullscreenCheckbox, new Separator(),
            volumeLabel,
            createSliderRow("主音量:", masterVolumeSlider),
            createSliderRow("音乐:", musicVolumeSlider),
            createSliderRow("音效:", sfxVolumeSlider),
            new Separator(),
            brightnessLabel,
            createSliderRow("亮度:", brightnessSlider, brightnessValueLabel)
        );

        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.getChildren().addAll(cancelButton, applyButton, saveButton);

        VBox mainBox = new VBox(20);
        mainBox.setAlignment(Pos.CENTER);
        mainBox.getChildren().addAll(titleLabel, settingsBox, buttonBox);

        root = new StackPane();
        root.getChildren().addAll(backgroundPane, mainBox);
    }

    private double getDoubleSetting(String key, double defaultValue) {
        try {
            return FXGL.getWorldProperties().getDouble(key);
        } catch (Exception e) {
            return defaultValue;
        }
    }

    private boolean getBoolSetting(String key, boolean defaultValue) {
        try {
            return FXGL.getWorldProperties().getBoolean(key);
        } catch (Exception e) {
            return defaultValue;
        }
    }

    private void setSetting(String key, Object value) {
        FXGL.getWorldProperties().setValue(key, value);
    }

    private Slider createVolumeSlider(String key, double defaultValue) {
        Slider slider = new Slider(0, 100, getDoubleSetting(key, defaultValue));
        slider.setShowTickLabels(true);
        slider.setShowTickMarks(true);
        slider.setMajorTickUnit(25);
        slider.valueProperty().addListener((obs, oldVal, newVal) -> setSetting(key, newVal.doubleValue()));
        return slider;
    }

    private HBox createSliderRow(String labelText, Slider slider) {
        return createSliderRow(labelText, slider, null);
    }

    private HBox createSliderRow(String labelText, Slider slider, Label valueLabel) {
        Label label = new Label(labelText);
        label.setFont(Font.font("Microsoft YaHei", FontWeight.NORMAL, 12));
        label.setTextFill(Color.WHITE);
        label.setMinWidth(60);

        HBox row = new HBox(8);
        row.setAlignment(Pos.CENTER_LEFT);
        if (valueLabel != null) {
            row.getChildren().addAll(label, slider, valueLabel);
        } else {
            Label pctLabel = new Label();
            pctLabel.textProperty().bind(javafx.beans.binding.Bindings.format("%.0f%%", slider.valueProperty()));
            row.getChildren().addAll(label, slider, pctLabel);
        }
        return row;
    }

    private Button createMenuButton(String text) {
        Button button = new Button(text);
        button.setFont(Font.font("Microsoft YaHei", FontWeight.NORMAL, 14));
        button.setMinWidth(80);
        button.setMinHeight(30);
        button.setStyle(
            "-fx-background-color: transparent; -fx-border-color: #4a90d9; " +
            "-fx-border-width: 2; -fx-border-radius: 5; -fx-text-fill: white; -fx-cursor: hand;"
        );

        button.setOnMouseEntered(e -> button.setStyle(
            "-fx-background-color: #4a90d9; -fx-border-color: #4a90d9; " +
            "-fx-border-width: 2; -fx-border-radius: 5; -fx-text-fill: white; -fx-cursor: hand;"
        ));

        button.setOnMouseExited(e -> button.setStyle(
            "-fx-background-color: transparent; -fx-border-color: #4a90d9; " +
            "-fx-border-width: 2; -fx-border-radius: 5; -fx-text-fill: white; -fx-cursor: hand;"
        ));

        return button;
    }

    private void applyAllSettings() {
        setSetting(ForgottenLegendsApp.KEY_FULLSCREEN, fullscreenCheckbox.isSelected());
        Stage stage = FXGL.getPrimaryStage();
        if (stage != null) {
            stage.setFullScreen(fullscreenCheckbox.isSelected());
        }

        double masterVol = masterVolumeSlider.getValue() / 100.0;
        FXGL.getSettings().setGlobalMusicVolume(musicVolumeSlider.getValue() / 100.0 * masterVol);
        FXGL.getSettings().setGlobalSoundVolume(sfxVolumeSlider.getValue() / 100.0 * masterVol);
    }

    public StackPane getRoot() {
        return root;
    }
}