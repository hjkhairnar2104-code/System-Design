package YoutubeObserver;

public interface Observable {
    void addUser(Observer Observer);
    void removeUser(Observer observer);
    void notifyUser();
}
