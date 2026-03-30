import java.sql.SQLOutput;

public class Video extends Media {
    int framerate;
    int resolution;
    public Video(double filesize,double duration,String title,int framerate,int resolution){
        super(filesize,duration,title);
        this.framerate=framerate;
        this.resolution=resolution;
    }
    public void display(){
        super.display();
        System.out.println("file size "+filesize+" duration "+duration+" Title "+title);
        System.out.println("framerate: " + framerate + " resolution: " + resolution);

    }
}
