package io.student.rangiffler.page;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class RegisterPage {

    public static String URL = "/register";

    private final SelenideElement usernameInput = $("#username");
    private final SelenideElement passwordInput = $("#password");
    private final SelenideElement passwordSubmit = $("#passwordSubmit");
    private final SelenideElement submitBtn = $("button.form__submit");
    private final SelenideElement signInBtn = $("a.form_sign-in");
    private final SelenideElement formError = $(".form__error");

    public RegisterPage registerUser(String username, String password, String submitPassword) {
        usernameInput.setValue(username);
        passwordInput.setValue(password);
        passwordSubmit.setValue(submitPassword);
        submitBtn.click();
        return new RegisterPage();
    }

    public void shouldSeeSignInButton() {
        signInBtn.shouldBe(visible);
    }

    public void checkError(String errorText) {
        formError
                .shouldBe(visible)
                .shouldHave(text(errorText));
    }
}
