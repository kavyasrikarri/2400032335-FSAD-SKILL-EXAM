package com.klef.fsad.exam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.entity.Invoice;
import com.klef.fsad.exam.service.InvoiceService;

@RestController
@RequestMapping("invoiceapi")
@CrossOrigin("*")
public class InvoiceController
{
   @Autowired
   private InvoiceService service;

   @PostMapping("/add")
   public String addInvoice(@RequestBody Invoice invoice)
   {
      return service.addInvoice(invoice);
   }

   @GetMapping("/displayall")
   public List<Invoice> displayInvoices()
   {
      return service.displayInvoices();
   }
}