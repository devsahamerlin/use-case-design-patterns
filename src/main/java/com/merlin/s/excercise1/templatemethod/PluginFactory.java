package com.merlin.s.excercise1.templatemethod;

public class PluginFactory {
    public static Plugin createPlugin() {
        return new PluginImpl();
    }
}
