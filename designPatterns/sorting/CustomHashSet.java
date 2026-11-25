package sorting;

import java.util.HashMap;

public class CustomHashSet<T> {
    private static final Object PRESENT = new Object();

    HashMap<T, Boolean> map;

    public CustomHashSet(){
        map = new HashMap<>();
    }

    public boolean add(T obj){
      return  map.put(obj, true) == null;
    }

    public boolean remove(T obj){
       return map.remove(obj) != null;
    }

    public boolean contains(T obj){
        return map.containsKey(obj);
    }

    public int size(){
        return map.size();
    }
}
