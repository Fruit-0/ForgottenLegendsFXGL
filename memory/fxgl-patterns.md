---
name: fxgl-patterns
description: FXGL 21 coding patterns and best practices - MUST USE THIS VERSION
type: reference
---

# FXGL 版本要求

**强制使用 FXGL 21** - 项目已升级到此版本，所有代码必须遵循 21 API。

## 版本信息

- FXGL: 21 (需要 JDK 21)
- Java: 21
- JavaFX: 21
- 发布日期: 2023-12-28

# Entity-Component Pattern

## Component as Data

```java
public class HealthComponent extends Component {
    private int hp = 100;
    public void damage(int amount) { hp -= amount; }
}
```

## Component as Behavior

```java
public class MoveComponent extends Component {
    private double speed = 100;
    @Override
    public void onUpdate(double tpf) {
        entity.translateX(speed * tpf);
    }
}
```

## Component Injection

FXGL auto-injects required components:

```java
public class PlayerComponent extends Component {
    private PhysicsComponent physics; // auto-injected
    private TransformComponent position; // auto-injected
}
```

# Collision Handling

## CollisionHandler Class

```java
public class PlayerCoinHandler extends CollisionHandler {
    public PlayerCoinHandler() {
        super(EntityType.PLAYER, EntityType.COIN);
    }
    @Override
    protected void onCollisionBegin(Entity p, Entity c) {
        c.removeFromWorld();
        inc("score", +10);
    }
}
```

## Collision Requirements

Both entities need: `CollidableComponent`, HitBox, Type

## Custom Polygon HitBox

```java
import com.almasb.fxgl.physics.BoundingShape;
import javafx.geometry.Point2D;

// 多边形碰撞区域
HitBox polygonBox = new HitBox("custom",
    BoundingShape.polygon(
        new Point2D(0, 0), new Point2D(30, 5),
        new Point2D(50, 30), new Point2D(25, 50)
    ));

// 或使用 double 数组
HitBox polygonBox2 = new HitBox("custom",
    BoundingShape.polygon(0, 0, 30, 5, 50, 30, 25, 50));
```

## Multiple HitBoxes

```java
entityBuilder()
    .bbox(new HitBox("BODY", BoundingShape.box(30, 50)))
    .bbox(new HitBox("WEAPON", BoundingShape.polygon(...)))
    .with(new CollidableComponent(true))
    .buildAndAttach();
```

# A* Pathfinding

```java
AStarGrid grid = AStarGrid.fromWorld(world, width, height, cellSize, cellSize,
    type -> type == WALL ? NOT_WALKABLE : WALKABLE);

entity.with(new CellMoveComponent(cellSize, cellSize, speed))
      .with(new AStarMoveComponent(grid));

astar.moveToCell(x, y);
```

# State Machine AI

```java
EntityState PATROL = new EntityState() {
    @Override protected void onUpdate(double tpf) { ... }
};

stateComponent.changeState(PATROL);
```

# Animation

```java
AnimatedTexture texture = texture("sprite.png")
    .toAnimatedTexture(frames, Duration.seconds(0.5));
texture.loop();

animationBuilder().translate(node).from(a).to(b).buildAndPlay();
```

# FXGL 21 DSL Style

```java
// 使用 FXGL 静态导入
import static com.almasb.fxgl.dsl.FXGL.*;

// 然后可以直接调用
getAppWidth();
getGameScene();
play("sound.mp3");
texture("player.png");
spawn("player", 100, 200);
```

# EntityBuilder 模式

```java
Entity player = entityBuilder()
    .at(100, 200)
    .type(EntityType.PLAYER)
    .bbox(new HitBox("body", BoundingShape.box(40, 60)))
    .with(new PhysicsComponent())
    .with(new CollidableComponent(true))
    .buildAndAttach();
```

# EntityFactory 模式

```java
@Spawns("player")
public Entity spawnPlayer(SpawnData data) {
    return entityBuilder()
        .from(data)
        .type(EntityType.PLAYER)
        .bbox(new HitBox("body", BoundingShape.box(40, 60)))
        .with(new PhysicsComponent())
        .with(new PlayerControlComponent())
        .build();
}
```

# 动态切换 HitBox (帧动画碰撞)

```java
public class FrameCollisionComponent extends Component {

    private BoundingBoxComponent bbox;

    private static final HitBox FRAME_0_BOX = new HitBox("body",
        BoundingShape.polygon(new Point2D(10, 5), new Point2D(35, 5),
            new Point2D(40, 30), new Point2D(35, 55), new Point2D(15, 55), new Point2D(8, 30)));

    private static final HitBox FRAME_2_BOX = new HitBox("attack",
        BoundingShape.polygon(new Point2D(15, 15), new Point2D(80, 10),
            new Point2D(85, 25), new Point2D(45, 35), new Point2D(30, 55), new Point2D(10, 50)));

    @Override
    public void onAdded() {
        bbox = entity.getBoundingBoxComponent();
    }

    public void setHitBoxForFrame(int frame) {
        bbox.clearHitBoxes();
        HitBox box = (frame == 2) ? FRAME_2_BOX : FRAME_0_BOX;
        bbox.addHitBox(box);
    }
}
```