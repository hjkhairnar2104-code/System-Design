package YoutubeObserver;
import java.util.*;

public class YoutubeChannel implements Observable {

    List<Observer>list=new ArrayList<>();
    @Override
    public void addUser(Observer observer) {
        list.add(observer);
    }

    @Override
    public void removeUser(Observer observer) {
        list.remove(observer);
    }

    @Override
    public void notifyUser() {
         for(Observer observer:list){
             observer.update();
         }
    }

    public void uploadVideo(){
        System.out.println(
                "New Video Uploaded"
        );
        notifyUser();
    }


}
