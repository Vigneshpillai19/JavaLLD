package designpatterns.factory;

import designpatterns.factory.UIFactory.UIFactory;

public class Flutter {
    String appVersion;
    String appName;
    SupportPlatform supportPlatform;

    public void changeRefreshRate(){
        System.out.println("Change Refresh Rate");
    }

    public void changeVolume(){
        System.out.println("Change Volume");
    }

    public void changeTheme(){
        System.out.println("Change Theme");
    }

    public String getAppVersion(){
        return "1.0.0";
    }

    public SupportPlatform getSupportPlatform(){
        return supportPlatform;
    }

    public void setSupportPlatform(SupportPlatform supportPlatform){
        this.supportPlatform = supportPlatform;
    }

    public UIFactory getUIFactory(){
        return UIFactoryFactory.getUIFactory(this.supportPlatform);
    }
}
