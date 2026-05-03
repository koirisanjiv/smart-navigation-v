package com.qaverse.smart.navigation.api;

import org.openqa.selenium.WebDriver;
import com.qaverse.smart.navigation.model.NavigationPath;

public interface NavigationExecutor {
    void navigate(WebDriver driver, NavigationPath path);
}