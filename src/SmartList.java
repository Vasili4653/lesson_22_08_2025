import java.util.LinkedList;

public class SmartList<E> {
    private LinkedList<E> items = new LinkedList<>();

    public void add(E item){
        this.items.add(item);
    }

    public SmartList<E> sort(Sortable<E> s) {
        LinkedList<E> dst = new LinkedList<>();
        dst.addAll(items);
        for(int i = 0; i < dst.size(); i++){
            E a = dst.get(i);
            for(int j = i + 1; j < dst.size(); j++){
                E b = dst.get(j);
                int res = s.sort(a, b);
                if (res == 0){// a == b
                    continue;
                }
                if(res < 0){// a < b
                    E tmp = dst.get(i);
                    dst.set(i, dst.get(j));
                    dst.set(j, tmp);
                }
            }
        }
        SmartList<E> smartDst = new SmartList<>();
        smartDst.items = dst;
        return smartDst;
    }
    public SmartList<E> filter(Filterable<E> f){
        SmartList<E> dst = new SmartList<>();
        for(E v:items){
            if(f.filter(v)){
                dst.items.add(v);
            }
        }
        return dst;
    }

    public <T> SmartList<T> map(Mappable<E, T> m){// объявляем Т в методе
        SmartList<T> dst = new SmartList<>();
        for( E v : items){
            dst.items.add(m.map(v));
        }
        return dst;
    }
}
