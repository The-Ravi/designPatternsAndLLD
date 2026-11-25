package sorting;

import java.util.LinkedList;

public class CustomHashMap2<K,V> {
    
    class HmNode{
        K key;
        V value;
        HmNode(K key, V value){
            this.key = key;
            this.value = value;
        }
    }

    private int size;
    private LinkedList<HmNode> [] bucket;

    public CustomHashMap2(){
        initBucket(4);
        this.size = 0;
    }

    private void initBucket(int size) {
       
        bucket = new LinkedList[size];

        for(int i =0 ; i< size; i++){
            bucket[i] = new LinkedList<>();
        }
        
    }

    public void put(K key, V value){
        int bi = hashFunction(key);
        int di = getDataIndex(key, bi);

    }

    private int getDataIndex(K key, int bi) {
       int di = 0;
       for(HmNode node : bucket[bi]){
        if(node.key == key) return di ;
          di ++;
       }

       return -1;
    }


    private boolean containsKey(K key){
        int bi = hashFunction(key);
        if(getDataIndex(key, bi) != -1) return true;
        return false;
    }

    private int hashFunction(K key) {
        return  key.hashCode() % bucket.length;
    }
}
