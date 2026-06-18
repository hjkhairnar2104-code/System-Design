package YoutubeObserver;

public class Main {
    public static void main(String[] args) {
        YoutubeChannel youtubeChannel=new YoutubeChannel();
        Observer u1=new User("Harsh");
        Observer u2=new User("prasad");
        youtubeChannel.addUser(u1);
        youtubeChannel.addUser(u2);

        youtubeChannel.uploadVideo();

    }
}
