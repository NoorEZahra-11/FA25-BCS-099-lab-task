public class LiveStream extends Video{
    boolean islive;
    String streamername;
    public LiveStream(double filesize,double duration,String title,int framerate,int resolution,boolean islive,String streamername){
        super(filesize,duration,title,framerate,resolution);
        this.islive=islive;
        this.streamername=streamername;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("file size "+filesize+" duration "+duration+" Title "+title);
        System.out.println("framerate: " + framerate + " resolution: " + resolution);
        System.out.println("streamer: " + streamername + " live: " + islive);
    }
}
