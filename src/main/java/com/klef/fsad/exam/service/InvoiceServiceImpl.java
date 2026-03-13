package com.klef.fsad.exam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.entity.Invoice;
import com.klef.fsad.exam.repository.InvoiceRepository;

@Service
public class InvoiceServiceImpl 
{
   @Autowired
   private InvoiceRepository repository;

   public String addInvoice(Invoice invoice)
   {
      repository.save(invoice);
      return "Invoice Added Successfully";
   }

   public List<Invoice> displayInvoices()
   {
      return repository.findAll();
   }
}