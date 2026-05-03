package com.qaverse.smart.navigation.engine;

import org.openqa.selenium.WebDriver;

import com.qaverse.smart.navigation.api.NavigationExecutor;
import com.qaverse.smart.navigation.model.NavigationPath;

public class DefaultNavigationExecutor implements NavigationExecutor {

    @Override
    public void navigate(WebDriver driver, NavigationPath path) {

        System.out.println("Navigating: "
                + path.getMainModule() + " -> "
                + path.getSubModule() + " -> "
                + path.getDeepModule());

        // TODO: actual UI navigation logic
    }
}