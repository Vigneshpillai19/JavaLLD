package designpatterns.factory.UIFactory;

import designpatterns.factory.components.button.Button;
import designpatterns.factory.components.button.IOSButton;
import designpatterns.factory.components.dropdown.Dropdown;
import designpatterns.factory.components.dropdown.IOSDropdown;
import designpatterns.factory.components.menu.IOSMenu;
import designpatterns.factory.components.menu.Menu;
import designpatterns.factory.components.scrollwheel.IOSScrollWheel;
import designpatterns.factory.components.scrollwheel.ScrollWheel;

public class IOSUIFactory implements UIFactory{
    @Override
    public Button createButton() {
        return new IOSButton();
    }

    @Override
    public Dropdown createDropdown() {
        return new IOSDropdown();
    }

    @Override
    public Menu createMenu() {
        return new IOSMenu();
    }

    @Override
    public ScrollWheel createScrollWheel() {
        return new IOSScrollWheel();
    }
}
