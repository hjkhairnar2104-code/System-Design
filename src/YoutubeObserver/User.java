package YoutubeObserver;

public class User implements Observer{
    String name;
    User(String s){
        name=s;
    }
    @Override
    public void update() {
        System.out.println(name+"Got notfications");
    }
}
