package io.student.rangiffler.page;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class MyTravelsPage {

    public static String URL = "/my-travels";

    private final SelenideElement worldMap = $("figure.worldmap__figure-container");
    private final SelenideElement headerTitle = $("h1").shouldHave(text("Rangiffler"));
    private final SelenideElement addPhotoBtn = $("button.MuiButton-containedPrimary");

    public void myTraverPageCheck() {
        headerTitle.shouldBe(visible);
        worldMap.shouldBe(visible);
        addPhotoBtn.shouldBe(visible);
    }

}
