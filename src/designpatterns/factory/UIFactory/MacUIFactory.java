package designpatterns.factory.UIFactory;

import designpatterns.factory.components.button.Button;
import designpatterns.factory.components.button.MacButton;
import designpatterns.factory.components.dropdown.Dropdown;
import designpatterns.factory.components.dropdown.MacDropdown;
import designpatterns.factory.components.menu.MacMenu;
import designpatterns.factory.components.menu.Menu;
import designpatterns.factory.components.scrollwheel.MacScrollWheel;
import designpatterns.factory.components.scrollwheel.ScrollWheel;

public class MacUIFactory implements UIFactory{
    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public Dropdown createDropdown() {
        return new MacDropdown();
    }

    @Override
    public Menu createMenu() {
        return new MacMenu();
    }

    @Override
    public ScrollWheel createScrollWheel() {
        return new MacScrollWheel();
    }
}
