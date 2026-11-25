package adapterDesignPattern;

public class PrinterAdapter implements Printer{

    private LegacyPrinter legacyPrinter;


    public  PrinterAdapter(LegacyPrinter printer) {
        this.legacyPrinter = printer;
    }

    @Override
    public void print() {
       legacyPrinter.printOld();
    }
    
}
