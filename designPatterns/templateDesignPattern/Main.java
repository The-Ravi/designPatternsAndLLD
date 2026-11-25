package templateDesignPattern;

public class Main {
    public static void main(String[] args) {
        DataProcessor  processor = new CsvDataProcessor();
        processor.processDataTemplate();

    }
}
    //Template Method is a behavioral design pattern where a parent class defines the skeleton of an algorithm and subclasses
    //  override specific steps without changing the overall algorithm structure. 
    // The template method is often made final to prevent subclasses from changing the sequence of operations.
