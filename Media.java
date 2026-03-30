

public class Media {
       double filesize;
       double duration;
       String title;

       public Media (double filesize,double duration,String title) {
           this.duration=duration;
           this.filesize=filesize;
           this.title=title;
       }

       public void display(){

           System.out.println("filesize "+filesize+"duration"+duration+"title"+title);
       }
       public void pause(){


       }
       public void stop(){


       }
       public void play( ){
            if (duration>0){
                System.out.println(title+" playing");
            }


       }
       public String toString(){

             return String.format("variables");
       }


}
