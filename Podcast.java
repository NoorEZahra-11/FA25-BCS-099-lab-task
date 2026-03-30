public class Podcast extends Audio{
    String hostname;
    int episodenumber;
    public Podcast (double filesize,double duration,String title,int bitrate,String artist,String hostname,int episodenumber){
        super(filesize,duration,title,bitrate,artist);
        this.episodenumber=episodenumber;
        this.hostname=hostname;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("filesize "+filesize+"duration"+duration+"title"+title);
        System.out.println("bitrate: " + bitrate + " artist: " + artist);
        System.out.println("hostname: " + hostname + " episode: " + episodenumber);
    }

    @Override
    public String toString() {

        return super.toString();
    }
}
