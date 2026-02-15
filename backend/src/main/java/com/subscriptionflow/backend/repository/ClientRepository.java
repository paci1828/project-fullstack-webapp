package com.subscriptionflow.backend.repository;

import com.subscriptionflow.backend.entity.Client;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    Page<Client> findByOrganizationId(Long organizationId, Pageable pageable);

    Optional<Client> findByIdAndOrganizationId(Long id, Long organizationId);

    Page<Client> findByOrganizationIdAndNameContainingIgnoreCase(Long organizationId, String name, Pageable pageable);
}
