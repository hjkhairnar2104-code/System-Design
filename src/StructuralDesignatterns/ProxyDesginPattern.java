package StructuralDesignatterns;

import java.util.HashMap;

interface videodownload{
    String getVideo(String name);
}

class RealVideoDownloader implements  videodownload{//this provides link of video
    @Override
    public String getVideo(String name) {
        System.out.println("video is donloading");
        return "video downloaded"+name;
    }
}

class ProxyVideoDownloader implements videodownload{
    private RealVideoDownloader downloader;
    HashMap<String,String>map=new HashMap<>();
    ProxyVideoDownloader(){
        downloader=new RealVideoDownloader();
    }
    @Override
    public String getVideo(String name) {
        if(map.containsKey(name)){
            System.out.println("Download from caching");
            return "video downloded"+map.get(name);
        }
        String video=downloader.getVideo(name);
        map.put(name,video);//name and its link is stored here.
        return video;
    }
}

public class ProxyDesginPattern {
    public static void main(String[] args){
        videodownload videodownload=new ProxyVideoDownloader();
        videodownload.getVideo("Java");
        videodownload.getVideo("Java");

    }
}
