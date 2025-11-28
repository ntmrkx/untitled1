import java.util.Iterator;

public class IteratorListik implements Iterator<Integer> {

    private Listik listik;
    private int actualIndex;

    public IteratorListik(Listik listik){
        this.listik = listik;
        this.actualIndex = listik.size() - 1;
    }

    @Override
    public boolean hasNext() {
        return actualIndex > -1;
    }

    @Override
    public Integer next() {
        actualIndex--;
        return listik.get(actualIndex+1);
    }
}
