package io.student.rangiffler.test.web;

import com.codeborne.selenide.Selenide;
import io.student.rangiffler.config.Config;
import io.student.rangiffler.jupiter.annotation.User;
import io.student.rangiffler.jupiter.extension.BrowserExtension;
import io.student.rangiffler.jupiter.extension.UserExtension;
import io.student.rangiffler.model.UserJson;
import io.student.rangiffler.page.LoginPage;
import io.student.rangiffler.page.MainPage;
import io.student.rangiffler.page.MyTravelsPage;
import io.student.rangiffler.service.UsersDbClient;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;


@ExtendWith({BrowserExtension.class,
        UserExtension.class})
public class LoginPageTest {

  private static final Config CFG = Config.getInstance();

  @User
  @Test
  void mainPageShouldBeDisplayedAfterSuccessLogin(UserJson user) {
    Selenide.open(CFG.frontUrl(), MainPage.class);

    UsersDbClient usersDbClient = new UsersDbClient();

    MainPage mainPage = new MainPage();
    mainPage.moveToLoginPage();

    LoginPage loginPage = new LoginPage();
    loginPage
            .loginUser(user.username(), "12345");

    MyTravelsPage myTravelsPage = new MyTravelsPage();
    myTravelsPage.myTraverPageCheck();

    usersDbClient.deleteUserIfExists(user.username());

  }

  @Test
  void userShouldStayOnLoginPageAfterLoginWithBadCredentials() {
    Selenide.open(CFG.frontAuthUrl() + LoginPage.URL, LoginPage.class);

    UsersDbClient usersDbClient = new UsersDbClient();
    usersDbClient.deleteUserIfExists("TestUser77");
    usersDbClient.createUser("TestUser77", "12345");

    MainPage mainPage = new MainPage();
    mainPage.moveToLoginPage();

    LoginPage loginPage = new LoginPage();
    loginPage
            .loginUser("TestUser", "12345678")
            .checkError("Неверные учетные данные пользователя");

    usersDbClient.deleteUserIfExists("TestUser77");
  }

}
