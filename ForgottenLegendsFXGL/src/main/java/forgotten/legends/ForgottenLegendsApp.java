package forgotten.legends;

import com.almasb.fxgl.app.GameApplication;
import com.almasb.fxgl.app.GameSettings;
import com.almasb.fxgl.dsl.FXGL;
import javafx.stage.Stage;

import java.io.*;
import java.util.Map;
import java.util.Properties;

/**
 * Forgotten Legends - 遗忘传说
 * 基于FXGL框架的角色扮演游戏
 */
public class ForgottenLegendsApp extends GameApplication {

    // 游戏设置保存的键
    public static final String KEY_FULLSCREEN = "fullscreen";
    public static final String KEY_MASTER_VOLUME = "masterVolume";
    public static final String KEY_MUSIC_VOLUME = "musicVolume";
    public static final String KEY_SFX_VOLUME = "sfxVolume";
    public static final String KEY_BRIGHTNESS = "brightness";

    // 设置文件路径 - 保存在游戏安装目录下的 config 文件夹
    // 游戏运行时的工作目录即为安装目录
    private static final String SETTINGS_DIR = "config";
    private static final String SETTINGS_FILE = SETTINGS_DIR + "/settings.properties";

    @Override
    protected void initSettings(GameSettings settings) {
        settings.setWidth(1280);
        settings.setHeight(720);
        settings.setTitle("遗忘传说 - Forgotten Legends");
        settings.setVersion("0.1.0");
        settings.setIntroEnabled(false);
        settings.setMainMenuEnabled(false); // 使用自定义菜单
        settings.setProfilingEnabled(false);
        settings.setCloseConfirmation(false);
    }

    @Override
    protected void initInput() {
        // 输入处理由各个场景自行管理
    }

    @Override
    protected void onPreInit() {
        // onPreInit 在 initGameVars 之前执行，此时属性还未注册
        // 所以这里不做任何操作，在 initGameVars 之后加载设置
    }

    /**
     * 从文件加载设置到 WorldProperties
     */
    private void loadSettingsFromFile() {
        File file = new File(SETTINGS_FILE);
        if (!file.exists()) {
            // 设置文件不存在，使用默认值
            return;
        }

        try (InputStream in = new FileInputStream(file)) {
            Properties props = new Properties();
            props.load(in);

            // 将文件中的设置写入 WorldProperties（覆盖默认值）
            if (props.containsKey(KEY_FULLSCREEN)) {
                FXGL.getWorldProperties().setValue(KEY_FULLSCREEN, Boolean.parseBoolean(props.getProperty(KEY_FULLSCREEN)));
            }
            if (props.containsKey(KEY_MASTER_VOLUME)) {
                FXGL.getWorldProperties().setValue(KEY_MASTER_VOLUME, Double.parseDouble(props.getProperty(KEY_MASTER_VOLUME)));
            }
            if (props.containsKey(KEY_MUSIC_VOLUME)) {
                FXGL.getWorldProperties().setValue(KEY_MUSIC_VOLUME, Double.parseDouble(props.getProperty(KEY_MUSIC_VOLUME)));
            }
            if (props.containsKey(KEY_SFX_VOLUME)) {
                FXGL.getWorldProperties().setValue(KEY_SFX_VOLUME, Double.parseDouble(props.getProperty(KEY_SFX_VOLUME)));
            }
            if (props.containsKey(KEY_BRIGHTNESS)) {
                FXGL.getWorldProperties().setValue(KEY_BRIGHTNESS, Double.parseDouble(props.getProperty(KEY_BRIGHTNESS)));
            }
        } catch (IOException e) {
            System.err.println("加载设置失败: " + e.getMessage());
        }
    }

    /**
     * 保存设置到文件
     */
    public static void saveSettingsToFile() {
        // 确保目录存在
        File dir = new File(SETTINGS_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        try (OutputStream out = new FileOutputStream(SETTINGS_FILE)) {
            Properties props = new Properties();

            // 从 WorldProperties 读取当前设置
            props.setProperty(KEY_FULLSCREEN, String.valueOf(FXGL.getWorldProperties().getBoolean(KEY_FULLSCREEN)));
            props.setProperty(KEY_MASTER_VOLUME, String.valueOf(FXGL.getWorldProperties().getDouble(KEY_MASTER_VOLUME)));
            props.setProperty(KEY_MUSIC_VOLUME, String.valueOf(FXGL.getWorldProperties().getDouble(KEY_MUSIC_VOLUME)));
            props.setProperty(KEY_SFX_VOLUME, String.valueOf(FXGL.getWorldProperties().getDouble(KEY_SFX_VOLUME)));
            props.setProperty(KEY_BRIGHTNESS, String.valueOf(FXGL.getWorldProperties().getDouble(KEY_BRIGHTNESS)));

            props.store(out, "Forgotten Legends 游戏设置");
        } catch (IOException e) {
            System.err.println("保存设置失败: " + e.getMessage());
        }
    }

    /**
     * 应用加载的设置到游戏系统
     */
    private void applyLoadedSettings() {
        double masterVolume = FXGL.getWorldProperties().getDouble(KEY_MASTER_VOLUME);
        double musicVolume = FXGL.getWorldProperties().getDouble(KEY_MUSIC_VOLUME);
        double sfxVolume = FXGL.getWorldProperties().getDouble(KEY_SFX_VOLUME);
        boolean fullscreen = FXGL.getWorldProperties().getBoolean(KEY_FULLSCREEN);

        // 应用音量设置
        FXGL.getSettings().setGlobalMusicVolume(musicVolume / 100.0 * masterVolume / 100.0);
        FXGL.getSettings().setGlobalSoundVolume(sfxVolume / 100.0 * masterVolume / 100.0);

        // 应用全屏设置（延迟执行，确保 Stage 已准备好）
        javafx.application.Platform.runLater(() -> {
            Stage stage = FXGL.getPrimaryStage();
            if (stage != null && fullscreen) {
                stage.setFullScreen(true);
            }
        });
    }

    @Override
    protected void initGameVars(Map<String, Object> vars) {
        // 默认值（首次运行时使用）
        vars.put(KEY_FULLSCREEN, false);
        vars.put(KEY_MASTER_VOLUME, 80.0);
        vars.put(KEY_MUSIC_VOLUME, 70.0);
        vars.put(KEY_SFX_VOLUME, 80.0);
        vars.put(KEY_BRIGHTNESS, 1.0);
    }

    @Override
    protected void initUI() {
        // 在JavaFX Application Thread上创建主菜单
        MainMenuController mainMenu = new MainMenuController();
        FXGL.getGameScene().addUINode(mainMenu.getRoot());
    }

    @Override
    protected void initGame() {
        // initGameVars 已执行，属性已注册
        // 从文件加载设置覆盖默认值
        loadSettingsFromFile();

        // 应用加载的设置
        applyLoadedSettings();
    }

    public static void main(String[] args) {
        launch(args);
    }
}