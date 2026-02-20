package com.qa.playwright;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.junit.Options;
import com.microsoft.playwright.junit.OptionsFactory;
import com.microsoft.playwright.junit.UsePlaywright;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;


import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * Тест проверки заголовка страницы https://playwright.dev/
 */
@UsePlaywright(PlaywrightConfig.class)
public class TitleTest implements OptionsFactory {

    // Ожидаемый заголовок страницы
    private static final String EXPECTED_TITLE =
            "Fast and reliable end-to-end testing for modern web apps | Playwright";

    /**
     * Настройка браузера для запуска.
     */
    @Override
    public Options getOptions() {
        String browserName = System.getProperty("browser", "chromium");
        return new Options()
                .setBrowserName(browserName)
                .setHeadless(true);
    }

    /**
     * Параметризированный тест: запускается на разных браузерах.
     */
    @ParameterizedTest
    @ValueSource(strings = {"chromium", "firefox"})
    void shouldHaveCorrectPageTitle(String browserName, Page page) {

        System.out.println("▶ Running test on browser: " + browserName);

        // 1️⃣ ACTION: Переход на страницу и ожидание полной загрузки
        page.navigate("https://playwright.dev/");

        // 2️⃣ ASSERTION: Проверка заголовка (с авто-ожиданием)
        assertThat(page).hasTitle(EXPECTED_TITLE);

        System.out.println("✅ Test passed on " + browserName);
    }
}