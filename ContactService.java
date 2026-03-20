package com.demo.contactapp.service;

import com.demo.contactapp.model.Contact;
import com.demo.contactapp.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ContactService {

   @Autowired
   private ContactRepository repo;

   public Contact saveContact(Contact s) {
       return repo.save(s);
   }

   public List<Contact> getAllContacts() {
       return repo.findAll();
   }

   public List<Contact> getByName(String name) {
       return repo.findByName(name);
   }

   @Transactional
   public void deleteByName(String name) {
       repo.deleteByName(name);
   }

}