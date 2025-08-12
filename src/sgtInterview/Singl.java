package sgtInterview;

public class Singl {
    Singl obj;
    private Singl(){}

    public synchronized Singl createInstance(){
        if(obj == null){
            obj = new Singl();
        }
        return obj;
    }
}
