package designpatterns.factory.UIFactory;

import designpatterns.factory.components.button.Button;
import designpatterns.factory.components.button.WindowsButton;
import designpatterns.factory.components.dropdown.Dropdown;
import designpatterns.factory.components.dropdown.WindowsDropdown;
import designpatterns.factory.components.menu.Menu;
import designpatterns.factory.components.menu.WindowsMenu;
import designpatterns.factory.components.scrollwheel.ScrollWheel;
import designpatterns.factory.components.scrollwheel.WindowsScrollWheel;

public class WindowsUIFactory implements UIFactory{
    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public Dropdown createDropdown() {
        return new WindowsDropdown();
    }

    @Override
    public Menu createMenu() {
        return new WindowsMenu();
    }

    @Override
    public ScrollWheel createScrollWheel() {
        return new WindowsScrollWheel();
    }
}
