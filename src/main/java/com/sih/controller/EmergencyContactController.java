package com.sih.controller;

import com.sih.entity.EmergencyContact;
import com.sih.service.EmergencyContactService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/emergency-contacts")
public class EmergencyContactController {

    private final EmergencyContactService service;

    public EmergencyContactController(EmergencyContactService service) {
        this.service = service;
    }

    @PostMapping
    public EmergencyContact createContact(
            @RequestBody EmergencyContact contact) {

        return service.createContact(contact);
    }

    @GetMapping
    public List<EmergencyContact> getAllContacts() {
        return service.getAllContacts();
    }

    @GetMapping("/{id}")
    public EmergencyContact getContact(
            @PathVariable Long id) {

        return service.getContactById(id);
    }

    @PutMapping("/{id}")
    public EmergencyContact updateContact(
            @PathVariable Long id,
            @RequestBody EmergencyContact contact) {

        return service.updateContact(id, contact);
    }

    @DeleteMapping("/{id}")
    public String deleteContact(@PathVariable Long id) {

        service.deleteContact(id);

        return "Emergency contact deleted successfully";
    }
}