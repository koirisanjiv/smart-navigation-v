package com.qaverse.smart.navigation.engine;

import org.openqa.selenium.WebDriver;

import com.qaverse.smart.navigation.api.NavigationExecutor;
import com.qaverse.smart.navigation.model.NavigationPath;

public class NavigationEngine {

    private final NavigationExecutor executor;

    public NavigationEngine(NavigationExecutor executor) {
        this.executor = executor;
    }

    public void navigate(WebDriver driver, NavigationPath path) {

        if (path == null) {
            throw new IllegalArgumentException("NavigationPath cannot be null");
        }

        executor.navigate(driver, path);
    }
}