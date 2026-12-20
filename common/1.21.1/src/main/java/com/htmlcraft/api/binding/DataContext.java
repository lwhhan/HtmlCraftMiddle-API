/*
 * Copyright (c) 2026 lwhhan
 *
 * This file is part of HtmlCraftMiddle API, a port of HtmlCraft API.
 * Original HtmlCraft API: Copyright (c) Yifei (https://github.com/19136644525lxy/HtmlCraft-API)
 *
 * Licensed under the GNU Lesser General Public License v2.1. See LICENSE.
 */
package com.htmlcraft.api.binding;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 数据绑定上下文。
 * 存储 {{variable}} 模板变量，供 HTML 模板渲染时替换。
 * 线程安全：使用 ConcurrentHashMap。
 */
public class DataContext {
    private final Map<String, Object> data = new ConcurrentHashMap<>();

    public void set(String key, Object value) {
        data.put(key, value);
    }

    public Object get(String key) {
        return data.get(key);
    }

    public String getString(String key) {
        Object val = data.get(key);
        return val == null ? "" : val.toString();
    }

    public boolean has(String key) {
        return data.containsKey(key);
    }

    public Map<String, Object> getAll() {
        return new java.util.HashMap<>(data);
    }

    public void clear() {
        data.clear();
    }
}
