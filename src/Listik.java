import java.util.ArrayList;
import java.util.Iterator;

public class Listik implements Iterable<Integer>{
    private ArrayList<Integer> listik;

    public void addNum(int num){
        listik.add(num);
    }

    public int size(){
        return listik.size();
    }

    @Override
    public Iterator<Integer> iterator() {
        return new IteratorListik(this);
    }

    public Integer get(int index){
        return listik.get(index);
    }
}
