package adapterDesignPattern;

public class Main1 {
    public static void main(String[] args) {
        LegacyPrinter printer = new LegacyPrinter();

        PrinterAdapter printerAdapter = new PrinterAdapter(printer);
        printerAdapter.print();
    }

    //The Adapter pattern is ideal when you need to make incompatible classes collaborate without changing their existing implementations,
    //  making it especially useful for integrating legacy systems or third-party libraries.
}
