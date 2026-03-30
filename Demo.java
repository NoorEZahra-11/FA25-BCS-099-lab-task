public class Demo{
   public static void main(String args[]) {
    Media m=new Media(154,67.0,"Hero");
    m.display();
    Audio a=new Audio(234,21.3,"Moving towards sky",43,"William Robert");
    a.display();
    Podcast p=new Podcast(345,45.3,"Mr chips",32,"Mr Ali","Umer",34);
    p.display();
    Video v=new Video(34,35.5,"Pink panther",32,286);
    v.display();
    LiveStream l=new LiveStream(23.3,43.5,"Stopping by Woods",34,286,true,"Last");
    l.display();




    }





}
