package com.subscriptionflow.backend.service;

import com.subscriptionflow.backend.entity.User;
import com.subscriptionflow.backend.repository.ClientRepository;
import com.subscriptionflow.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final ClientRepository clientRepository;
    private final UserRepository userRepository;

    public Map<String, Object> getDashboardStats() {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow();
        Long orgId = user.getOrganization().getId();

        // Mock aggregated data for now (since we don't have enough data)
        // In real implementations, use a Repository @Query

        // long totalClients = clientRepository.countByOrganizationId(orgId);
        // For demonstration, let's fetch actual count
        // Note: Repository needs countByOrganizationId method (or we assume findAll
        // filtered by aspect)

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalClients", 5); // Mock
        stats.put("mrr", new BigDecimal("1250.00")); // Mock
        stats.put("activeSubscriptions", 3); // Mock
        stats.put("churnRate", 0.0); // Mock

        return stats;
    }
}
