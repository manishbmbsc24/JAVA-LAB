class Printer {
    synchronized void printDocument(String doc) {
        System.out.println(Thread.currentThread().getName() + " printing: " + doc);
        try { Thread.sleep(1000); } catch (InterruptedException e) { }
        System.out.println(doc + " printing complete.");
    }
}

class PrintJob extends Thread {
    Printer printer;
    String doc;
    PrintJob(Printer p, String d) {
        printer = p;
        doc = d;
    }
    public void run() {
        printer.printDocument(doc);
    }
}

public class Lab7_PrintQueue {
    public static void main(String[] args) {
        Printer p = new Printer();
        new PrintJob(p, "Report.pdf").start();
        new PrintJob(p, "Invoice.docx").start();
        new PrintJob(p, "Summary.txt").start();
    }
}
