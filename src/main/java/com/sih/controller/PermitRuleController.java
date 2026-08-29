package com.sih.controller;

import com.sih.entity.PermitRule;
import com.sih.service.PermitRuleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/permit-rules")
public class PermitRuleController {

    private final PermitRuleService service;

    public PermitRuleController(PermitRuleService service) {
        this.service = service;
    }

    @PostMapping
    public PermitRule createPermitRule(@RequestBody PermitRule permitRule) {
        return service.createPermitRule(permitRule);
    }

    @GetMapping
    public List<PermitRule> getAllPermitRules() {
        return service.getAllPermitRules();
    }

    @GetMapping("/destination/{destination}")
    public List<PermitRule> getByDestination(
            @PathVariable String destination) {

        return service.getPermitRulesByDestination(destination);
    }

    @GetMapping("/{id}")
    public PermitRule getById(@PathVariable Long id) {
        return service.getPermitRuleById(id);
    }

    @DeleteMapping("/{id}")
    public String deletePermitRule(@PathVariable Long id) {

        service.deletePermitRule(id);

        return "Permit rule deleted successfully";
    }
}