/*
 * Copyright (c) 2026 lwhhan
 *
 * This file is part of HtmlCraftMiddle API, a port of HtmlCraft API.
 * Original HtmlCraft API: Copyright (c) Yifei (https://github.com/19136644525lxy/HtmlCraft-API)
 *
 * Licensed under the GNU Lesser General Public License v2.1. See LICENSE.
 */
package com.htmlcraft.api.core;

/**
 * DOM 节点接口，元素节点和文本节点均实现此接口。
 */
public interface HtmlNode {

    /** 获取父元素，根节点的父节点为 null */
    HtmlElement parent();

    /** 是否为元素节点 */
    boolean isElement();

    /** 是否为文本节点 */
    boolean isText();
}
