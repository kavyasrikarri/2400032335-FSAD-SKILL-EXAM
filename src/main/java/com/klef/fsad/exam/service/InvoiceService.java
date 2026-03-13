package com.klef.fsad.exam.service;

import java.util.List;

import com.klef.fsad.exam.entity.Invoice;

public interface InvoiceService 
{
   public String addInvoice(Invoice invoice);
   public List<Invoice> displayInvoices();
}