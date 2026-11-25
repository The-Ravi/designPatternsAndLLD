package templateDesignPattern;

public abstract class DataProcessor {
    
    public final void processDataTemplate(){ //final because we dont want the tempalate to be changed by any subclass
        readData();
        processData();
        saveData();
    }
    
    public abstract void readData();
    public abstract void processData();

    public void saveData() {
        System.out.println("Saving data to the database...");
    }
}
