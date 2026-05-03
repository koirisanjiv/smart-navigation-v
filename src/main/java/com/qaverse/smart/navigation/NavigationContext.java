package com.qaverse.smart.navigation;

import com.qaverse.smart.navigation.model.NavigationPath;

public final class NavigationContext {

    private static final ThreadLocal<NavigationPath> NAVIGATION = new ThreadLocal<>();

    private NavigationContext() {}

    public static void set(NavigationPath path) {
        NAVIGATION.set(path);
    }

    public static NavigationPath get() {
        return NAVIGATION.get();
    }

    public static void clear() {
        NAVIGATION.remove();
    }
}