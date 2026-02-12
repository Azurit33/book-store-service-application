package com.epam.rd.autocode.spring.project.controller;

import com.epam.rd.autocode.spring.project.dto.ClientDTO;
import com.epam.rd.autocode.spring.project.service.ClientService;
import com.epam.rd.autocode.spring.project.service.impl.ClientBlockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;
    private final ClientBlockService clientBlockService;

    @GetMapping
    @PreAuthorize("hasRole('EMPLOYEE')")
    public List<ClientDTO> getAllClients() {
        return clientService.getAllClients();
    }

    @GetMapping("/{email}")
    @PreAuthorize("hasRole('EMPLOYEE')")
    public ClientDTO getClientByEmail(@PathVariable String email) {
        return clientService.getClientByEmail(email);
    }

    @PutMapping("/{email}")
    @PreAuthorize("hasRole('EMPLOYEE')")
    public ClientDTO updateClient(
            @PathVariable String email,
            @Valid @RequestBody ClientDTO client) {

        return clientService.updateClientByEmail(email, client);
    }

    @DeleteMapping("/{email}")
    @PreAuthorize("hasRole('EMPLOYEE')")
    public void deleteClient(@PathVariable String email) {
        clientService.deleteClientByEmail(email);
    }

    @PutMapping("/{email}/block")
    @PreAuthorize("hasRole('EMPLOYEE')")
    public void blockClient(@PathVariable String email) {
        clientBlockService.block(email);
    }

    @PutMapping("/{email}/unblock")
    @PreAuthorize("hasRole('EMPLOYEE')")
    public void unblockClient(@PathVariable String email) {
        clientBlockService.unblock(email);
    }

    @PostMapping
    public ClientDTO addClient(@Valid @RequestBody ClientDTO client) {
        return clientService.addClient(client);
    }
}
