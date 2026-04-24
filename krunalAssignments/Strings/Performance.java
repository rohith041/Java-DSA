public class Performance {
    public static void main(String[] args) {
        String series = "";
        
        for(int i=0; i<26; i++){
            char ch = (char)('a' + i);
            series += ch;
        }
        System.out.println(series);
    }
}
// this require the O(n^2) complexity
//because everytime the loop runs from start 
// And the previos strings doesnt have any rferance and waste of space
// everytime it look like {a, ab, abc, abcd, abcde, ............ , abcdefghijklmnopqrstuvwxy}  this all will have no referance and all are of waste of spacce
// to avoid this we use string builder


//C:\Users\chinn\OneDrive\Desktop\krunalAssignments\Strings