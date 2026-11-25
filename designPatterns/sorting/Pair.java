package sorting;

public class Pair implements Comparable<Pair>{
    
    private int id;
    private String name;

    Pair(int id, String name){
        this.id = id;
        this.name = name;
    }

    public int getId(){
        return this.id;
    }
    public String getName(){
        return this.name;
    }

    public int compareTo(Pair p){
        if(p.id > this.id) return 1;
        else if(p.id < this.id ) return -1;
        else{
            return 0;
        }
    }
}
