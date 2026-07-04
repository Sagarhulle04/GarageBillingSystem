package service;

import entity.Invoice;

import java.sql.SQLException;
import java.util.List;

public class BillingSystem {

    public InvoiceService invoiceService;
    public CustomerService customerService;

    public  void createInvoice(int customerid, int vechileId, List<Integer> serviceIds) throws SQLException {

        for(int serviceId : serviceIds) {
            invoiceService.addInvoice(new Invoice(0,customerid, vechileId, serviceId));
        }
    }

    public void showInvoice() throws SQLException {
        List<Invoice> invoices = invoiceService.getListOfInvoice();

        for(Invoice invoice : invoices) {
            System.out.println(invoice);
        }

        System.out.println("Invoice generated");
    }

}
