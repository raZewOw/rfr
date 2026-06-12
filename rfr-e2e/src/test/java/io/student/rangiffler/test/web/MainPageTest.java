package io.student.rangiffler.test.web;

import com.codeborne.selenide.Selenide;
import io.student.rangiffler.config.Config;
import io.student.rangiffler.page.MainPage;
import org.junit.jupiter.api.Test;


public class MainPageTest {

  private static final Config CFG = Config.getInstance();

  @Test
  void moveToLoginPageTest() {

    Selenide.open(CFG.frontUrl(), MainPage.class);

    MainPage mainPage = new MainPage();
    mainPage.moveToLoginPage();
    
  }

  @Test
  void moveToRegisterPageTest() {

    Selenide.open(CFG.frontUrl(), MainPage.class);

    MainPage mainPage = new MainPage();
    mainPage.moveToRegisterPage();

  }
}
