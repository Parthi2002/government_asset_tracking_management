package com.gov.asset.controller;

import com.gov.asset.model.Complaint;
import com.gov.asset.service.ComplaintService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/complaints")
@CrossOrigin(origins = "*")
public class ComplaintController {
    @Autowired
    private ComplaintService complaintService;

    @GetMapping
    public List<Complaint> getAll() {
        return complaintService.getAllComplaints();
    }

    @PostMapping
    public Complaint register(@RequestBody Complaint complaint) {
        return complaintService.registerComplaint(complaint);
    }

    @PatchMapping("/{id}/status")
    public Complaint updateStatus(@PathVariable Long id, @RequestParam String status) {
        return complaintService.updateStatus(id, status);
    }

    @GetMapping("/client/{clientId}")
    public List<Complaint> getByClient(@PathVariable Long clientId) {
        return complaintService.getByClient(clientId);
    }
}
