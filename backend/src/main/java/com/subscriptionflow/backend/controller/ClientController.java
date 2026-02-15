package com.subscriptionflow.backend.controller;

import com.subscriptionflow.backend.dto.ApiResponse;
import com.subscriptionflow.backend.dto.ClientDto;
import com.subscriptionflow.backend.service.ClientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @GetMapping
    public ResponseEntity<ApiResponse<Page<ClientDto>>> listClients(Pageable pageable) {
        return ResponseEntity.ok(
                ApiResponse.success(clientService.listClients(pageable), "Clients retrieved"));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ClientDto>> createClient(@RequestBody ClientDto dto) {
        return ResponseEntity.ok(
                ApiResponse.success(clientService.createClient(dto), "Client created"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ClientDto>> getClient(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.success(clientService.getClient(id), "Client retrieved"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ClientDto>> updateClient(@PathVariable Long id, @RequestBody ClientDto dto) {
        try {
            return ResponseEntity.ok(
                    ApiResponse.success(clientService.updateClient(id, dto), "Client updated"));
        } catch (Exception e) {
            log.error("Error updating client: ", e);
            throw e;
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteClient(@PathVariable Long id) {
        clientService.deleteClient(id);
        return ResponseEntity.ok(
                ApiResponse.success(null, "Client deleted"));
    }
}
