package org.example.ports.repository;

import org.example.domain.model.LoanTransaction;
import java.util.List;
import java.util.Optional;

public interface LoanRepository {
    void save(LoanTransaction loan);
    List<LoanTransaction> findByUserId(String userId);
    Optional<LoanTransaction> findById(String id);
}
