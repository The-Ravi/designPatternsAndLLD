package observerDesignPattern;

import java.util.ArrayList;

public class YoutubeChannel1 implements Subject{

    ArrayList<Observer> observerList;
    YoutubeChannel1(){
        observerList = new ArrayList<>();
    }
    @Override
    public void registerObserver(Observer observer) {
       observerList.add(observer);
    }

    @Override
    public void unregisterObserver(Observer observer) {
        int index = observerList.indexOf(observer);
        if(index >=0) observerList.remove(observer);
    }

    @Override
    public void notifyObserver(String msg) {
        for(Observer o : observerList){
           o.update(msg);
        }
    }
    
    public void newVideoAdded(String msg){
        notifyObserver(msg);
    }
    
}
