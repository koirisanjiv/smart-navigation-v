package com.qaverse.smart.navigation.hooks;

import java.util.ServiceLoader;

import org.openqa.selenium.WebDriver;

import com.qaverse.smart.core.context.TestContext;
import com.qaverse.smart.core.hooks.HookOrder;
import com.qaverse.smart.core.hooks.TestHook;
import com.qaverse.smart.navigation.api.NavigationExecutor;
import com.qaverse.smart.navigation.engine.NavigationEngine;
import com.qaverse.smart.navigation.model.NavigationPath;

public class NavigationHook implements TestHook {

    private final NavigationEngine engine;

    public NavigationHook() {
        this.engine = new NavigationEngine(loadExecutor());
    }

    private NavigationExecutor loadExecutor() {
        return ServiceLoader.load(NavigationExecutor.class)
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("No NavigationExecutor implementation found"));
    }

    @Override
    public void beforeTest(TestContext context) {

        WebDriver driver = context.getDriver();
        NavigationPath path = context.get("navigationPath");

        if (path == null) {
            return; // ✅ DO NOT FAIL → product-level framework must be safe
        }

        engine.navigate(driver, path);
    }

    @Override
    public int order() {
        return HookOrder.NAVIGATION;
    }
}