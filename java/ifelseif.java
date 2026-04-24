// finding biggest from three numbers using if else - if conditional statement
public class ifelseif {
    public static void main(String[] args) {

        int x = 96;
        int y = 64;
        int z = 125;

        if (x > y && x > z){
            System.out.println("the biggest value is x : "+ x);
        }
        else if (y > z){
            System.out.println("the biggest value is y: "+ y);
        }
        else{
            System.out.println("the biggest value is z: "+ z);
        }
    }
}
