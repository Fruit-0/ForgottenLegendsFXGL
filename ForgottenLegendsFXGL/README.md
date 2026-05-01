# Forgotten Legends FXGL (遗忘传说)

基于FXGL框架开发的角色扮演游戏，复刻原Godot版本的游戏菜单系统。

## 项目结构

```text
ForgottenLegendsFXGL/
├── pom.xml                   # Maven构建配置
├── src/main/java/
│   └── forgotten/legends/
│       ├── ForgottenLegendsApp.java  # 游戏主类
│       ├── MainMenuController.java   # 主菜单控制器
│       ├── SettingsController.java   # 设置菜单控制器
│       ├── OpeningStoryController.java # 开场剧情控制器
│       ├── GameSceneController.java  # 游戏场景控制器
│       └── MessagePopup.java         # 提示弹窗组件
├── config/
│   └── settings.properties    # 游戏设置（自动生成）
└── src/main/resources/
    └── assets/               # 游戏资源文件夹
```

## 功能特性

- **主菜单**: 包含开始游戏、继续游戏、设置、关于、退出游戏按钮
- **开场剧情**: 自动播放剧情文本，支持跳过功能
- **设置菜单**: 全屏模式、音量控制、亮度调节
- **设置持久化**: 自动保存到 `config/settings.properties`
- **提示弹窗**: 用于显示消息和确认对话框

## 运行方式

```bash
# 编译项目
mvn compile

# 运行游戏
mvn exec:java

# 或使用 JavaFX Maven Plugin
mvn javafx:run

# 打包 JAR
mvn package
```

## 技术栈

- **FXGL 21**: Java游戏开发框架（需要 JDK 21）
- **JavaFX 21**: UI界面渲染
- **Java 21**: 编程语言
- **Maven**: 构建工具

## 原项目参考

本项目参考原Godot引擎项目: https://github.com/Fruit-0/forgotten-legends/tree/main/game