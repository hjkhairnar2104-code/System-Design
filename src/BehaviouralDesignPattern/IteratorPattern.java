package BehaviouralDesignPattern;

import java.util.ArrayList;
import java.util.List;

class Video{
    private String title;
    Video(String title){
        this.title=title;
    }
    public void play(){
        System.out.println("Playing a title");
    }
}

interface Iterator{
    boolean hasNext();
    Video next();
}

class Playlist{
    private List<Video>videos=new ArrayList<>();
    public void addVideo(String title){
        videos.add(new Video(title));
    }
    public Video getVideo(int index){
        return videos.get(index);
    }
    public int size(){
        return videos.size();
    }
    public Iterator createIterator(){
        return new PlaylistIterator(this);
    }
}
class PlaylistIterator implements Iterator{
    private Playlist playlist;
    private int index=0;

    public PlaylistIterator(Playlist playlist){
        this.playlist=playlist;
    }
    @Override
    public boolean hasNext() {
        return index< playlist.size();
    }

    @Override
    public Video next() {
        return playlist.getVideo(index++);
    }
}



public class IteratorPattern {
    public static void main(String[] args){
        Playlist playlist=new Playlist();
        playlist.addVideo("Java");
        playlist.addVideo("SpringBoot");
        Iterator iterator=playlist.createIterator();
        while (iterator.hasNext()){
            iterator.next().play();
        }
    }
}
