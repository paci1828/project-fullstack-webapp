package com.subscriptionflow.backend.service;

import com.subscriptionflow.backend.dto.ClientDto;
import com.subscriptionflow.backend.entity.Client;
import com.subscriptionflow.backend.entity.Organization;
import com.subscriptionflow.backend.entity.User;
import com.subscriptionflow.backend.repository.ClientRepository;
import com.subscriptionflow.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;
    private final UserRepository userRepository;

    private User getCurrentUser() {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public Page<ClientDto> listClients(Pageable pageable) {
        User user = getCurrentUser();
        Organization org = user.getOrganization();

        return clientRepository.findByOrganizationId(org.getId(), pageable)
                .map(this::mapToDto);
    }

    public ClientDto createClient(ClientDto dto) {
        User user = getCurrentUser();

        Client client = Client.builder()
                .organization(user.getOrganization())
                .name(dto.getName())
                .email(dto.getEmail())
                .vatNumber(dto.getVatNumber())
                .address(dto.getAddress())
                .notes(dto.getNotes())
                .build();

        Client saved = clientRepository.save(client);
        return mapToDto(saved);
    }

    public ClientDto getClient(Long id) {
        User user = getCurrentUser();
        Client client = clientRepository.findByIdAndOrganizationId(id, user.getOrganization().getId())
                .orElseThrow(() -> new RuntimeException("Client not found"));
        return mapToDto(client);
    }

    @Transactional
    public ClientDto updateClient(Long id, ClientDto dto) {
        log.info("Updating client id: {} with data: {}", id, dto);
        User user = getCurrentUser();
        Client client = clientRepository.findByIdAndOrganizationId(id, user.getOrganization().getId())
                .orElseThrow(() -> new RuntimeException("Client not found"));

        client.setName(dto.getName());
        client.setEmail(dto.getEmail());
        client.setVatNumber(dto.getVatNumber());
        client.setAddress(dto.getAddress());
        client.setNotes(dto.getNotes());

        try {
            Client saved = clientRepository.save(client);
            log.info("Client updated successfully: {}", saved);
            return mapToDto(saved);
        } catch (Exception e) {
            log.error("Error updating client: ", e);
            throw e;
        }
    }

    @Transactional
    public void deleteClient(Long id) {
        User user = getCurrentUser();
        Client client = clientRepository.findByIdAndOrganizationId(id, user.getOrganization().getId())
                .orElseThrow(() -> new RuntimeException("Client not found"));

        clientRepository.delete(client);
    }

    private ClientDto mapToDto(Client client) {
        return ClientDto.builder()
                .id(client.getId())
                .name(client.getName())
                .email(client.getEmail())
                .vatNumber(client.getVatNumber())
                .address(client.getAddress())
                .notes(client.getNotes())
                .build();
    }
}
