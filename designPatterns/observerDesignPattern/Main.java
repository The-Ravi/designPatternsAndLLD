package observerDesignPattern;

public class Main {

    public static void main(String [] args){
        User1 user1 = new User1();
        User2 user2 = new User2();

        YoutubeChannel1 channel1 = new YoutubeChannel1();
        channel1.registerObserver(user2);
        channel1.registerObserver(user1);

        channel1.newVideoAdded("new video bhdadana added");
    }

    //observer pattern is used where we are using pub - sub model

    //The Observer Design Pattern is a behavioral design pattern where one object (the Subject) maintains a list of dependent objects (Observers) 
    // and automatically notifies them when its state changes.
}

