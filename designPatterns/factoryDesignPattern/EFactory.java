package factoryDesignPattern;

public class EFactory {
    
    public Emp getDeveloper(String value){

        if(value.equalsIgnoreCase("android")){
            return new Ad();
        }else if(value.equalsIgnoreCase("web")){
            return new Wd();
        }else{
            return null;
        }

    }
}
