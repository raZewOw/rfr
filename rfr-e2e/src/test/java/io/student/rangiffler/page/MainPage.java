package io.student.rangiffler.page;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class MainPage {

    public static String URL = "/";

    private final SelenideElement loginBtn = $("button.landing__content-button");
    private final SelenideElement registerBtn = $("a.landing__content-button");

    public LoginPage moveToLoginPage() {
        loginBtn.click();
        return new LoginPage();
    }

    public RegisterPage moveToRegisterPage() {
        registerBtn.click();
        return new RegisterPage();
    }
}
