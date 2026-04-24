class theatre{
    public void show(){
        System.out.println("the show is running");
    }
}

abstract class Movie {
    public abstract void name();
}


public class AnonymousInnercClass {
    public static void main(String[] args) {
        
        theatre t = new theatre()
        {
            public void show(){
                System.out.println("The next show is at  3:00 pm");
            } 
        };
        t.show();

        Movie m = new Movie() {
            public void name(){
                System.out.println("the movie is salaar");
                
            } 
        };
        m.name();
    }
}

/* if the comments were removed for above it will print   The next show is at  3:00 pm */
/* line num 7-9 and 22-28 we are achiving abstract class using anonymous inner class without any concrete class */