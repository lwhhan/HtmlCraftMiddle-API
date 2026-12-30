/*
 * Copyright (c) 2026 lwhhan
 *
 * This file is part of HtmlCraftMiddle API, a port of HtmlCraft API.
 * Original HtmlCraft API: Copyright (c) Yifei (https://github.com/19136644525lxy/HtmlCraft-API)
 *
 * Licensed under the GNU Lesser General Public License v2.1. See LICENSE.
 */
package com.htmlcraft.api;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * HtmlCraftMiddle API 主入口类（Fabric 1.21.1 版）。
 * <p>实现 {@link ModInitializer}，在游戏加载阶段完成 API 初始化。
 * <p>原理：Fabric 通过 fabric.mod.json 中 entrypoints.main 指定的类调用 onInitialize，
 * 与 Forge 的 @Mod 注解 + FMLJavaModLoadingContext 等价。
 */
public class HtmlCraftAPI implements ModInitializer {
    public static final String MOD_ID = "htmlcraftmiddleapi";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        try {
            com.htmlcraft.api.render.HtmlImages.install();
        } catch (Throwable t) {
            LOGGER.warn("HtmlCraftMiddle API image support unavailable", t);
        }
        LOGGER.info("HtmlCraftMiddle API 初始化 (Fabric 1.21.1)");
    }

    /** 构建 ResourceLocation 便捷方法（1.21 起构造器私有，改用 fromNamespaceAndPath） */
    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
