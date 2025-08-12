package designpatterns.factory;

import designpatterns.factory.UIFactory.UIFactory;
import designpatterns.factory.components.button.Button;
import designpatterns.factory.components.dropdown.Dropdown;
import designpatterns.factory.components.menu.Menu;
import designpatterns.factory.components.scrollwheel.ScrollWheel;

public class Main {
    public static void main(String[] args) {
        Flutter flutterApp = new Flutter();
        flutterApp.setSupportPlatform(SupportPlatform.ANDROID);

        // App Building Code
        UIFactory uiFactory = flutterApp.getUIFactory();
        Button button = uiFactory.createButton();
        Menu menu = uiFactory.createMenu();
        Dropdown dropdown = uiFactory.createDropdown();
        ScrollWheel scrollWheel = uiFactory.createScrollWheel();
    }
}