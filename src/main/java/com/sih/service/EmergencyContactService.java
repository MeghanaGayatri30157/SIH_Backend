package com.sih.service;

import com.sih.entity.EmergencyContact;
import com.sih.repository.EmergencyContactRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmergencyContactService {

    private final EmergencyContactRepository repository;

    public EmergencyContactService(EmergencyContactRepository repository) {
        this.repository = repository;
    }

    public EmergencyContact createContact(EmergencyContact contact) {
        return repository.save(contact);
    }

    public List<EmergencyContact> getAllContacts() {
        return repository.findAll();
    }

    public EmergencyContact getContactById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public EmergencyContact updateContact(
            Long id,
            EmergencyContact updatedContact) {

        EmergencyContact existingContact =
                repository.findById(id).orElse(null);

        if (existingContact == null) {
            return null;
        }

        existingContact.setName(updatedContact.getName());
        existingContact.setPhone(updatedContact.getPhone());
        existingContact.setRelationship(
                updatedContact.getRelationship()
        );

        return repository.save(existingContact);
    }

    public void deleteContact(Long id) {
        repository.deleteById(id);
    }
}