package sorting;

import java.util.HashMap;
import java.util.LinkedList;

public class CustomHashMap <K,V>{
    
     class HmNode{
        K key;
        V value;
        public HmNode(K Key, V value){
            this.key = key;
            this.value = value;
        }
    }
        private int size;
        private LinkedList<HmNode> [] bucket ;

        public CustomHashMap(){
            initBucket(4);
            size = 0;
        }

        public void initBucket(int s){
            bucket = new LinkedList[s];
            
            for(int b = 0 ; b < bucket.length; b++){
                bucket[b] = new LinkedList<>();
            }
        }

        public void put(K key, V value) throws Exception{
            int bi = hasFunc(key);
            int di = getIndexWithinBucket(key, bi);

            if(di == -1){
                HmNode node = new HmNode(key, value);
                bucket[bi].add(node);
                size ++;
            }else{
                HmNode node = bucket[bi].get(di);
                node.value = value;
            }

            double lambda = size/bucket.length;

            if(lambda >= 2){
                reshash();
            }

        }
        public boolean containsKey(K key){
            int bi = hasFunc(key);
            int di = getIndexWithinBucket(key, bi);
            if(di != -1) return true;
            return false;
        }

        public V remove(K key){
            int bi = hasFunc(key);
            int di = getIndexWithinBucket(key, bi);
            if(di != -1){
                    HmNode node = bucket[bi].remove(di);
                    size --;
                    return node.value;
            }
            return null;
        }


        public V get(K key){
            int bi = hasFunc(key);
            int di = getIndexWithinBucket(key, bi);
            if(containsKey(key)){
                if(di != -1){
                    HmNode node = bucket[bi].get(di);
                    return node.value;
                }
            }
            return null;
        }

        private int getIndexWithinBucket(K key, int bi) {
          int di = 0;
          for(HmNode node : bucket[bi]){
                if(node.key == key){
                    return di;
                }
                di ++;
          }
          return -1;
        }

        private int hasFunc(K key) {
          int h = key.hashCode() % bucket.length;

          return h;
        }
        // HashMap<Integer, Integer> map = new HashMap<>();

        // for(Map.Entry<Integer, Integer> set: map.entrySet()){
        //     System.out.println(set.getKey(), set.getValue());
        // }

        public void reshash() throws Exception{
            LinkedList<HmNode> [] old = bucket;
            initBucket(2* old.length);
            size =0;
            for(int i = 0 ; i < old.length; i++){
                for(HmNode node : bucket[i]){
                    put(node.key, node.value);
                }
            }
        }
}

