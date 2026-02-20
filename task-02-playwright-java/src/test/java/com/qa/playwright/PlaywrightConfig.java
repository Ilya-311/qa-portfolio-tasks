package com.qa.playwright;

import com.microsoft.playwright.junit.Options;
import com.microsoft.playwright.junit.OptionsFactory;

public class PlaywrightConfig implements OptionsFactory {

    @Override
    public Options getOptions() {
        return new Options()
                .setHeadless(true);
    }
}