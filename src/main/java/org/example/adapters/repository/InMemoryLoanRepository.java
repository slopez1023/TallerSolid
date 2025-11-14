package org.example.adapters.repository;

import org.example.domain.model.LoanTransaction;
import org.example.ports.repository.LoanRepository;

import java.util.*;

public class InMemoryLoanRepository implements LoanRepository {

    private final Map<String, LoanTransaction> store = new HashMap<>();

    @Override
    public void save(LoanTransaction loan) {
        store.put(loan.getId(), loan);
    }

    @Override
    public List<LoanTransaction> findByUserId(String userId) {
        List<LoanTransaction> list = new ArrayList<>();
        for (LoanTransaction lt : store.values()) {
            if (lt.getUserId().equals(userId)) {
                list.add(lt);
            }
        }
        return list;
    }

    @Override
    public Optional<LoanTransaction> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }
}
