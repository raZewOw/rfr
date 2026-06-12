package io.student.rangiffler.page;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage {

    public static String URL = "/login";

    private final SelenideElement usernameInput = $("input[name='username']");
    private final SelenideElement passwordInput = $("input[name='password']");
    private final SelenideElement submitBtn = $(".form__submit");
    private final SelenideElement formError = $(".form__error");

    public LoginPage loginUser(String username, String password) {
        usernameInput.setValue(username);
        passwordInput.setValue(password);
        submitBtn.click();
        return new LoginPage();
    }

    public void checkError(String errorText) {
        formError
                .shouldBe(visible)
                .shouldHave(text(errorText));
    }
}
