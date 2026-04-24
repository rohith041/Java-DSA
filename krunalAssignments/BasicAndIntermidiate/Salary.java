package BasicAndIntermidiate;
public class Salary {
    public static void main(String[] args) {
        
        int salary = 1000;

        if(salary <= 10000)
        {
            salary = salary + (salary * 10/100);
        }
        else if( salary <= 20000 && salary >10000)
        {
            salary = salary +  (salary * 20/100) ;
        }
        else 
            salary =  salary + (salary * 30/100);
            System.out.println(salary);
    }
}
