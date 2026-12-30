# HtmlCraftMiddle API

> Minecraft 1.21.1 Fabric HTML/CSS GUI 渲染引擎

> [!IMPORTANT]
> **非官方移植（Unofficial Port）**：本仓库是 [HtmlCraft API](https://github.com/19136644525lxy/HtmlCraft-API) 的**非官方移植版**，由 lwhhan 移植到 Minecraft 1.21.1 Fabric，不是原作者发布的版本，与原仓库官方无关。
>
> - 原仓库（官方）：https://github.com/19136644525lxy/HtmlCraft-API
> - 移植授权：已获原作者 Yifei 同意。原作者原话：“可以的，不过分发时要表明是非官方移植，后续我会把版本往下移的，移植说明和授权放在 readme 开头，就这样。”
> - 原作者后续会把官方版本的支持版本往下移（可能官方也会支持 1.21.1），届时请优先使用原仓库的官方版本。
> - 本项目按 LGPL-2.1 开源，版权与署名见文末「许可证」。

## 简介

**HtmlCraftMiddle API** 是一个轻量级的 HTML/CSS 渲染引擎，将 Web 前端技术引入 Minecraft GUI 开发。开发者无需学习复杂的 Minecraft GUI API（`GuiGraphics`、`Widget`、`AbstractContainerScreen` 等），只需编写 HTML + CSS 即可构建精美的游戏界面。

---

## 特性

| 特性 | 说明 |
|------|------|
| HTML 解析 | 支持常见 HTML 标签、属性、嵌套结构、HTML 实体（命名/十进制/十六进制） |
| CSS 样式 | 支持标签/类/ID/通配/属性选择器、后代/子代/兄弟组合符、结构伪类（:first-child、:nth-child、:not 等）与内联 style，按 CSS 优先级层叠（含 `!important`） |
| CSS 变量与继承 | 支持 `--var: value` + `var(--x, fallback)`；color / font-size / line-height / text-align 自动继承 |
| 响应式单位 | `px`、`em`、`rem`、`vw`、`vh`、`%`，百分比按父内容区解析 |
| 长写属性 | `padding-top`、`margin-left`、`border-*-color/width`、`line-height`、`min/max-width/height`、`box-sizing` |
| 交互状态 | `:hover`、`:active`、`:focus`（按元素状态实时重新计算样式） |
| 图像渲染 | `<img src>` 与 `background-image: url()`，object-fit 支持 fill/contain/cover/none，纹理按需注册/释放 |
| 定位与变换 | `position: fixed`（viewport 基准）、`transform: translate()/scale()`（绘制与命中同步） |
| 视图复用 | `HtmlView` 可脱离 Screen 渲染到任意位置（HUD / 容器界面） |
| 过渡动效 | `transition` 颜色与透明度（paint-only 插值，不触发布局） |
| 布局引擎 | Block 布局、Flexbox 弹性布局、CSS Grid 网格布局 |
| 视觉效果 | 线性渐变、圆角边框、分边颜色、阴影模拟、透明度（作用于背景/边框/渐变/阴影） |
| 交互系统 | 按钮点击事件、鼠标滚轮滚动容器、命中测试、文本自动换行 |
| 行内混排 | 文本、inline 元素与块级元素按 DOM 顺序混排，块级元素自动换行，支持 `vertical-align` |
| 事件系统 | `click`/`pointerdown`/`pointerup`/`keydown`/`keyup`/`input`/`change`/`submit`，支持冒泡与 `preventDefault()` |
| 表单控件 | `input`（text/checkbox/radio）、`textarea`、`select`、`form` + `submit`，焦点与光标闪烁 |
| 模板 DSL | `{{#if}}`/`{{#each}}`/`{{else}}`、点号路径与比较运算，输出自动 HTML 转义 |
| 模板引擎 | `{{variable}}` 变量替换、数据绑定上下文 |
| 线程安全 | ConcurrentHashMap、CopyOnWriteArrayList |

---

## 环境要求

| 依赖 | 版本 |
|------|------|
| Minecraft | 1.21.1 |
| Fabric Loader | >=0.19.3 |
| Fabric API | 0.116.19+1.21.1 |
| Java | 21 |

---

## 安装

### 作为模组前置依赖

- Fabric 1.21.1：将 `HtmlCraftMiddle API-2.0.0+1.21.1fabric.jar` 放入 `mods` 文件夹

### 作为开发依赖

**Fabric 1.21.1 版**（Mojang 官方映射，配合 Loom 复合构建）：

```gradle
dependencies {
    modImplementation 'com.htmlcraft.api:htmlcraftmiddleapi:2.0.0+1.21.1fabric'
}
```

> **版本号语义**：`2.0.0+1.21.1fabric` 采用 semver 的 build metadata（`+` 之后是构建信息），比较值等于 `2.0.0`，下游依赖可直接写 `>=2.0.0` 或 `[2.0.0,)`；若写成 `2.0.0-1.21.1fabric` 会被解析为预发布版（低于 `2.0.0`），导致 Fabric Loader 的 `>=2.0.0` 判定失败。

**Maven 发布**：上述坐标需要构件先进入仓库。工程内置 `maven-publish`，在 `fabric/1.21.1` 模块目录执行（JDK 21）：

```bash
./gradlew publishToMavenLocal    # 发布到本机 ~/.m2
# 发布到私有仓库：
./gradlew publish -PmavenRepoUrl=https://your-nexus/repository/releases/ \
                  -PmavenRepoUser=user -PmavenRepoPassword=pass
```

消费端仓库：`repositories { mavenLocal() }`（或对应私有仓库地址）。

**GitHub Packages**：本模块也可直接发布到 GitHub Packages（仓库 `lwhhan/HtmlCraftMiddle-API`）。凭据用本项目专属键 `hcp.gpr.user` / `hcp.gpr.key`，写在全局 `gradle.properties`（`GRADLE_USER_HOME\gradle.properties`，Windows 默认 `%USERPROFILE%\.gradle\gradle.properties`）里；专属键不会覆盖本机其他模组使用的 `gpr.*`：

```properties
hcp.gpr.user=<GitHub 用户名>
hcp.gpr.key=<带 write:packages 权限的 PAT>
```

```bash
./gradlew publishAllPublicationsToGitHubPackagesRepository
```

也可临时覆盖：`-Phcp.gpr.user=... -Phcp.gpr.key=...`，或改用环境变量 `GITHUB_ACTOR` / `GITHUB_TOKEN`（CI 可直接复用 Actions 自带的 token）。消费端：

```gradle
repositories {
    maven {
        url = uri('https://maven.pkg.github.com/lwhhan/HtmlCraftMiddle-API')
        credentials {
            username = System.getenv('GITHUB_ACTOR')
            password = System.getenv('GITHUB_TOKEN')
        }
    }
}
```

注意：发布用的 PAT 需勾选 `write:packages`；首次发布后构件会出现在仓库的 Packages 页面。

**公开静态仓库（免 token）**：仓库内置 `.github/workflows/publish-public-maven.yml`，推送 `v*` 标签或手动触发 Actions 后，会构建并把构件发布到 `gh-pages` 分支的静态 Maven 仓库。GitHub Pages 已指向该分支根目录，直接可用；若 `github.io` 访问受限，改用下面的 raw 地址（同一分支，内容一致）。消费端：

```gradle
repositories {
    // Pages 已开启
    maven { url = uri('https://lwhhan.github.io/HtmlCraftMiddle-API/') }
    // 或者未开启 Pages 时直接用 raw（同样无需认证）
    // maven { url = uri('https://raw.githubusercontent.com/lwhhan/HtmlCraftMiddle-API/gh-pages/') }
}
```

也可在本机生成同款静态仓库：把 `HCP_PUBLIC_REPO` 指向同一目录，在 `fabric/1.21.1` 目录执行一次 `publishAllPublicationsToPublicRepoRepository`。


Fabric 版推荐通过 `includeBuild` 引入源码工程以便调试：

```gradle
// settings.gradle（1.21.1）
includeBuild '../HtmlCraftMiddle-API/fabric/1.21.1'
```

---

## 快速上手

> 以下示例使用 Fabric 1.21.1（Mojang 官方映射）API。

### 1. 通过 Builder 创建界面

```java
import com.htmlcraft.api.HtmlRendererAPI;
import com.htmlcraft.api.binding.DataContext;
import com.htmlcraft.api.screen.HtmlScreen;
import net.minecraft.network.chat.Component;

DataContext data = new DataContext();
data.set("title", "我的界面");
data.set("content", "Hello, Minecraft!");

HtmlScreen screen = HtmlRendererAPI.createScreen(Component.literal("My Screen"))
    .html("<div class='container'>" +
          "  <h1>{{title}}</h1>" +
          "  <p>{{content}}</p>" +
          "  <button id='btn-ok'>确定</button>" +
          "</div>")
    .css(".container { padding: 20px; background: #1a1a2e; border-radius: 10px; }" +
         "h1 { color: #e94560; font-size: 16px; }" +
         "p { color: #ffffff; }" +
         "#btn-ok { background: #0f3460; color: #ffffff; border-radius: 6px; padding: 8px; }")
    .data(data)
    .onClick(event -> {
        if ("btn-ok".equals(event.element().getId())) {
            System.out.println("玩家点击了确定按钮");
        }
    })
    .build();

Minecraft.getInstance().setScreen(screen);
```

### 2. 继承 HtmlScreen 自定义界面

```java
public class MyScreen extends HtmlScreen {

    public MyScreen() {
        super(Component.literal("My Screen"));
    }

    @Override
    protected String getHtml() {
        return "<div class='root'>自定义内容</div>";
    }

    @Override
    protected String getCss() {
        return ".root { padding: 16px; background: #2d2d44; }";
    }
}
```

## 核心 API

### HtmlRendererAPI

统一入口，提供 Builder 模式创建 HTML Screen。

| 方法 | 说明 |
|------|------|
| `createScreen(Component title)` | 创建 Screen 构建器 |

### HtmlRendererAPI.Builder

链式构建器，配置 HTML、CSS、数据和事件。

| 方法 | 说明 |
|------|------|
| `html(String html)` | 设置 HTML 内容 |
| `css(String css)` | 设置 CSS 样式表 |
| `data(DataContext context)` | 设置模板数据上下文 |
| `onClick(Consumer<ClickEvent> handler)` | 设置点击事件回调 |
| `preferredSize(int w, int h)` | 一次性设置内容区尺寸（等价于构造后调用 `setPreferredSize`） |
| `build()` | 构建 HtmlScreen 实例 |

### HtmlScreen

HTML 渲染屏幕基类，继承自 Minecraft `Screen`。

| 方法 | 说明 |
|------|------|
| `getHtml()` | 抽象方法，子类提供 HTML 内容 |
| `getCss()` | 可重写，子类提供 CSS 样式 |
| `setClickHandler(Consumer<ClickEvent>)` | 设置点击事件处理器 |
| `setPreferredSize(int w, int h)` | 设置内容区尺寸（居中布局） |
| `rebuild()` | 重建渲染管线（数据变更后刷新） |
| `getRootLayout()` | 获取布局根节点 |
| `getPipeline()` | 获取渲染管线 |

### HtmlScreen.ClickEvent

点击事件，包含被点击的元素和坐标。

| 方法 | 说明 |
|------|------|
| `element()` | 被点击的 DOM 元素 |
| `button()` | 鼠标按键（0=左键，1=右键，2=中键） |
| `x()` / `y()` | 点击坐标 |

### DataContext

模板变量上下文，线程安全。

| 方法 | 说明 |
|------|------|
| `set(String key, Object value)` | 设置变量 |
| `get(String key)` | 获取变量 |
| `getString(String key)` | 获取字符串值 |
| `has(String key)` | 检查变量是否存在 |
| `clear()` | 清除所有变量 |

### HtmlElement

DOM 元素节点。

| 方法 | 说明 |
|------|------|
| `tagName()` | 获取标签名 |
| `getId()` | 获取 id 属性 |
| `hasClass(String)` | 检查是否包含 class |
| `getAttribute(String)` | 获取属性值 |
| `children()` | 获取子节点列表 |

---

## 支持的 CSS 属性

### 布局

| 属性 | 可选值 |
|------|--------|
| `display` | `block` / `flex` / `inline` / `grid` / `none` |
| `flex-direction` | `row` / `column` |
| `justify-content` | `flex-start` / `center` / `flex-end` / `space-between` / `space-around` |
| `align-items` | `flex-start` / `center` / `flex-end` / `stretch` |
| `gap` | 像素值 |
| `grid-template-columns` | `repeat(N, 1fr)` |

### 盒模型

| 属性 | 说明 |
|------|------|
| `width` / `height` | 像素值，`auto` |
| `padding` | 像素值 |
| `margin` | 像素值 |
| `border-width` | 像素值 |

### 视觉效果

| 属性 | 可选值 |
|------|--------|
| `background` | `#RRGGBB` / `#RRGGBBAA` |
| `background` (渐变) | `linear-gradient(to bottom, #color1, #color2)` |
| `color` | 文字颜色 |
| `border-color` | 边框颜色 |
| `border-radius` | 圆角像素值 |
| `box-shadow` | `offsetX offsetY blur spread #color` |
| `opacity` | `0.0` - `1.0` |

### 文本

| 属性 | 可选值 |
|------|--------|
| `font-size` | 像素值 |
| `text-align` | `left` / `center` / `right` |

### 定位与溢出

| 属性 | 可选值 |
|------|--------|
| `position` | `static` / `relative` / `absolute` / `fixed` |
| `overflow-x` / `overflow-y` | `visible` / `hidden` / `scroll` / `auto` |
| `z-index` | 整数 |

---

## 模板引擎

HTML 中使用 `{{variable}}` 占位符，在 `init()` 阶段由 `TemplateEngine.render()` 替换为 `DataContext` 中的值。

```java
DataContext data = new DataContext();
data.set("player_name", "Steve");
data.set("level", 30);

// HTML 模板
String html = "<div>玩家: {{player_name}} | 等级: {{level}}</div>";
```

特殊字符会被自动转义为 HTML 实体，防止注入。

---

## 渲染管线

```
HTML 字符串
    ↓
HtmlParser（解析为 DOM 树）
    ↓
StyleSheet + CssParser（加载 CSS 规则）
    ↓
StyleCalculator（计算每个元素的最终样式）
    ↓
LayoutEngine（执行布局，生成 LayoutNode 树）
    ↓
RenderPipeline（生成并执行渲染指令）
    ↓
GuiGraphics（绘制到 Minecraft 屏幕）
```

---

## 包结构

```
com.htmlcraft.api
├── HtmlCraftAPI.java          // 模组主类
├── HtmlRendererAPI.java       // 对外统一入口 + Builder
├── core/
│   ├── HtmlDocument.java      // HTML 文档
│   ├── HtmlElement.java       // DOM 元素节点
│   ├── HtmlNode.java          // DOM 节点接口
│   └── HtmlText.java          // DOM 文本节点
├── parser/
│   ├── HtmlParser.java        // HTML 解析器
│   └── CssParser.java         // CSS 解析器
├── style/
│   ├── StyleSheet.java        // CSS 样式表
│   ├── StyleCalculator.java   // 样式计算器
│   └── ComputedStyle.java     // 计算后的样式
├── layout/
│   ├── LayoutEngine.java      // 布局引擎
│   └── LayoutNode.java        // 布局节点
├── render/
│   ├── RenderPipeline.java    // 渲染管线
│   ├── RenderContext.java     // 渲染上下文
│   ├── RenderCommand.java     // 渲染指令接口
│   └── commands/              // 具体渲染指令
│       ├── FillRectCommand.java
│       ├── DrawTextCommand.java
│       ├── DrawBorderCommand.java
│       └── BlitTextureCommand.java
├── binding/
│   ├── DataContext.java       // 数据绑定上下文
│   └── TemplateEngine.java    // 模板引擎
└── screen/
    └── HtmlScreen.java        // HTML 渲染屏幕基类
```

---

## 点击事件

可点击元素包括：
- `<button>` 标签
- `<a>` 标签
- 带有 `id` 属性的任意元素

点击后通过 `ClickEvent` 回调，可通过 `event.element().getId()` 判断点击了哪个元素。

---

## 滚动支持

对设置了 `overflow-y: scroll` 或 `overflow-y: auto` 的元素，鼠标滚轮在其区域内滚动时会自动触发滚动。每步滚动 20 像素。

---

## 许可证

LGPL-2.1

- Copyright (c) 2026 lwhhan（HtmlCraftMiddle API，1.21.1 Fabric 移植）
- 原项目 [HtmlCraft API](https://github.com/19136644525lxy/HtmlCraft-API) 版权归 Yifei 所有，本项目在其基础上移植，按 LGPL-2.1 同样开源

## 作者

- Yifei（原版 HtmlCraft API）
- lwhhan（1.21.1 Fabric 移植）
