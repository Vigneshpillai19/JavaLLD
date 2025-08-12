package designpatterns.factory;

import designpatterns.factory.SupportPlatform;
import designpatterns.factory.UIFactory.*;

public class UIFactoryFactory {
    public static UIFactory getUIFactory(SupportPlatform supportPlatform){
        return switch(supportPlatform){
            case ANDROID -> new AndroidUIFactory();
            case IOS -> new IOSUIFactory();
            case MAC -> new MacUIFactory();
            case WINDOWS -> new WindowsUIFactory();
        };
    }
}
