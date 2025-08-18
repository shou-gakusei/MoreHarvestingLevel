# Tier Addon  
*Forge 1.20.1 - 新增挖掘等级 / Add new mining tiers*

---

## 🌟 简介 / Introduction  
**More Harvesting Level** 是一个轻量级 Forge 模组，为 **1.20.1** 添加了 **三个新的挖掘等级（mining level 5~7）**，可供整合包作者或数据包作者自由调用，**不修改原有任何材料**。

This lightweight Forge mod for **1.20.1** introduces **three new mining tiers (level 5~7)** without touching any existing material.  
Perfect for modpack or datapack makers who need higher pickaxe levels.

---

## 🚀 特性 / Features  

| 等级 / Tier | 内部 ID (harvestTier)   | 推荐用途 / Usage            |
|-------------|------------------------|----------------------------|
| 5           | `tieraddon:level_5`    | 5级挖掘等级 / mining tier 5 |
| 6           | `tieraddon:level_6`    | 6级挖掘等级 / mining tier 6 |
| 7           | `tieraddon:level_7`    | 7级挖掘等级 / mining tier 5 |

---

## 📦 安装 / Installation  
1. 把 **tieraddon-*.jar** 放入 **mods** 文件夹即可。  （尽量使用JDK21）
   Drop the **tieraddon-*.jar** into the **mods** folder.（USE JDK21 PLS）

2. 无需额外依赖！ / No extra dependencies!

---

## 🔧 数据包用法 / Datapack Usage  
在方块 JSON 中直接引用：  
Use in block JSON directly:

```json
"harvestTier": "tieraddon:level_5"
```

---
