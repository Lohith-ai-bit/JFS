import java.util.ArrayList;
public class List{

    public static void main(String[] args){
        ArrayList<Integer> Seen = new ArrayList<>();
        Seen.add(34);
        Seen.add(67);
        Seen.add(34);
        Seen.add(33);
        Seen.add(67);
        Seen.add(68);
        Seen.add(2,45);
        Seen.set(2,10);
        int a = Seen.get(1);
        System.out.println(a);
        Seen.remove(2);
        Seen.remove(Integer.valueOf(67));
        Seen.size();
        Seen.isEmpty();
        Seen.contains(33);
        for(int i=0;i<Seen.size();i++){
            System.out.println(Seen.get(i));
        }
        System.out.println(Seen);





    }

}