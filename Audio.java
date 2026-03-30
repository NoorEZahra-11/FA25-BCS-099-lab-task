public class Audio extends Media {
    int bitrate;
    String artist;
    public Audio(double filesize,double duration,String title,int bitrate,String artist){
        super(filesize,duration,title);
        this.artist=artist;
        this.bitrate=bitrate;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("filesize "+filesize+"duration"+duration+"title"+title);
        System.out.println("bitrate: " + bitrate + " artist: " + artist);
    }

    @Override
    public String toString() {

        return super.toString();
    }
}
