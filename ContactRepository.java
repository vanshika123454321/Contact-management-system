package com.demo.contactapp.repository;

import com.demo.contactapp.model.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ContactRepository extends JpaRepository<Contact, Integer> {

    List<Contact> findByName(String name);
    void deleteByName(String name);

}