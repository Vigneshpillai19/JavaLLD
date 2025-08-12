package designpatterns.factory.UIFactory;

import designpatterns.factory.components.button.Button;
import designpatterns.factory.components.dropdown.Dropdown;
import designpatterns.factory.components.menu.Menu;
import designpatterns.factory.components.scrollwheel.ScrollWheel;

public interface UIFactory {
    Button createButton();

    Dropdown createDropdown();

    Menu createMenu();

    ScrollWheel createScrollWheel();
}
