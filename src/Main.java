public class Main {
    public static void main(String[] args) {

        Listik listik = new Listik();
        listik.addNum(5);
        listik.addNum(10);
        listik.addNum(15);
        listik.addNum(20);
        listik.addNum(25);
        listik.addNum(30);
        listik.addNum(35);
        listik.addNum(40);
        listik.addNum(45);

        IteratorListik iterator = (IteratorListik) listik.iterator();

        while (iterator.hasNext()){
            System.out.println(iterator.next());
        }

    }
}