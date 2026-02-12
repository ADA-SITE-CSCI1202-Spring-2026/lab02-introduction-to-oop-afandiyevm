package week03;

import week03.invoice.Invoice;

public class InvoiceTest {
        public static void main(String[] args) {
            Invoice a = new Invoice("Part1", "Description test", 5, 5.0);

            System.out.println(a.getInvoiceAmount());
        }
}
