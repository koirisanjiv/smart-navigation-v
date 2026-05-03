package com.qaverse.smart.navigation.model;

public class NavigationPath {

    private final String mainModule;
    private final String subModule;
    private final String deepModule;

    public NavigationPath(String mainModule, String subModule, String deepModule) {
        this.mainModule = mainModule;
        this.subModule = subModule;
        this.deepModule = deepModule;
    }

    public String getMainModule() {
        return mainModule;
    }

    public String getSubModule() {
        return subModule;
    }

    public String getDeepModule() {
        return deepModule;
    }
}