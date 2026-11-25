package sorting;

public class Random implements Comparable<Random>{
    private int id;
    private String name;

    public Random(int id, String name){
        this.id = id;
        this.name = name;
    }

    public int getId(){
        return this.id;
    }

    public String getName(){
        return this.name;
    }


    @Override
    public int compareTo(Random o) {
        return o.name.compareTo(this.name);
    }

    
}
