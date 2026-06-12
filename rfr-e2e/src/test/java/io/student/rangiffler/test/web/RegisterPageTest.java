package io.student.rangiffler.test.web;

import com.codeborne.selenide.Selenide;
import io.student.rangiffler.config.Config;
import io.student.rangiffler.jupiter.extension.BrowserExtension;
import io.student.rangiffler.page.RegisterPage;
import io.student.rangiffler.service.UsersDbClient;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;


@ExtendWith(BrowserExtension.class)
public class RegisterPageTest {

  private static final Config CFG = Config.getInstance();

  @Test
  void shouldRegisterNewUser() {
    Selenide.open(CFG.frontAuthUrl() + RegisterPage.URL, RegisterPage.class);

    UsersDbClient usersDbClient = new UsersDbClient();
    usersDbClient.deleteUserIfExists("TestUser555");

    RegisterPage registerPage = new RegisterPage();
    registerPage
            .registerUser("TestUser555", "12345", "12345")
            .shouldSeeSignInButton();
  }

  @Test
  void shouldNotRegisterUserWithExistingUserName() {
    Selenide.open(CFG.frontAuthUrl() + RegisterPage.URL, RegisterPage.class);

    UsersDbClient usersDbClient = new UsersDbClient();
    usersDbClient.deleteUserIfExists("TestUser1");
    usersDbClient.createUser("TestUser1", "12345");

    RegisterPage registerPage = new RegisterPage();
    registerPage
            .registerUser("TestUser1", "12345", "12345")
            .checkError("Username `TestUser1` already exists");

    usersDbClient.deleteUserIfExists("TestUser1");
  }

  @Test
  void shouldShowErrorIfPasswordAndConfirmPasswordAreNotEqual() {
    Selenide.open(CFG.frontAuthUrl() + RegisterPage.URL, RegisterPage.class);

    UsersDbClient usersDbClient = new UsersDbClient();
    usersDbClient.deleteUserIfExists("TestUser1");

    RegisterPage registerPage = new RegisterPage();
    registerPage
            .registerUser("TestUser1", "12345", "22151")
            .checkError("Passwords should be equal");
  }

}
