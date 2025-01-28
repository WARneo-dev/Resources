package com.coding.accounts.audit;

import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component("auditAwareImpl")
public class AuditAwareImpl implements AuditorAware<String> {

    /**
     * Returns the currently authenticated user or 'SYSTEM' if no user is authenticated.
     *
     * @return an Optional containing the currently authenticated user or 'SYSTEM'
     */
    @Override
    public Optional<String> getCurrentAuditor() {
        //TODO use spring security to get the current user
        return Optional.of("SYSTEM");
    }
}
