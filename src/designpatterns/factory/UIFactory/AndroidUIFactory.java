package designpatterns.factory.UIFactory;

import designpatterns.factory.components.button.AndroidButton;
import designpatterns.factory.components.button.Button;
import designpatterns.factory.components.dropdown.AndroidDropdown;
import designpatterns.factory.components.dropdown.Dropdown;
import designpatterns.factory.components.menu.AndroidMenu;
import designpatterns.factory.components.menu.Menu;
import designpatterns.factory.components.scrollwheel.AndroidScrollWheel;
import designpatterns.factory.components.scrollwheel.ScrollWheel;

public class AndroidUIFactory implements UIFactory{

    @Override
    public Button createButton() {
        return new AndroidButton();
    }

    @Override
    public Dropdown createDropdown() {
        return new AndroidDropdown();
    }

    @Override
    public Menu createMenu() {
        return new AndroidMenu();
    }

    @Override
    public ScrollWheel createScrollWheel() {
        return new AndroidScrollWheel();
    }
}
