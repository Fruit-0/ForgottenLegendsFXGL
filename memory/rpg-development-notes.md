---
name: rpg-development-notes
description: RPG game specific development notes and design patterns for FXGL
type: project
---

# 2D RPG 像素游戏开发要点

**Why:** 用户想开发一个 FXGL 2D RPG 像素游戏
**How to apply:** 所有 RPG 相关功能开发都应遵循此指南

## 核心实体类型

| 类型 | 用途 | 必要组件 |
|------|------|---------|
| PLAYER | 玩家角色 | Physics, Collidable, PlayerComponent |
| NPC | 非玩家角色 | DialogComponent, Interactable |
| ENEMY | 敌人 | Physics, Collidable, AIComponent, HPComponent |
| ITEM | 可拾取道具 | Collidable, ItemComponent |
| DOOR | 门/传送点 | Collidable, TriggerComponent |
| WALL | 墙壁障碍 | Physics(static) |
| TRIGGER | 触发区域 | Collidable, 无视图 |

## RPG 特有系统

### 对话系统
```java
// 使用 FXGL 对话编辑器或自定义
getDialogService().showInputBox("NPC says...", response -> {
    // 处理玩家回应
});
```

### 物品系统
```java
public class ItemComponent extends Component {
    private String name;
    private ItemType type; // WEAPON, CONSUMABLE, KEY
    private int value;
}
```

### 角色属性
```java
public class StatsComponent extends Component {
    private int hp, maxHp;
    private int mp, maxMp;
    private int attack, defense;
    private int level;
}
```

### 任务触发器
```java
@Spawns("trigger")
public Entity newTrigger(SpawnData data) {
    return entityBuilder(data)
        .type(EntityType.TRIGGER)
        .bbox(new HitBox(BoundingShape.box(width, height)))
        .with(new CollidableComponent(true))
        .with("questId", data.get("questId"))
        .build();
}
```

## 地图设计

- 使用 Tiled Map Editor 创建 .tmx 文件
- 定义 tile 属性：collision, type
- 多层级：背景层、物体层、触发层

## 像素艺术注意

- 保持整数坐标避免模糊
- 使用 `setScaleOrigin()` 正确翻转角色
- 精灵表每帧尺寸一致