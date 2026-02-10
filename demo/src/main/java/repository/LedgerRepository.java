package repository;

import org.springframework.data.jpa.repository.JpaRepository;

import entity.Ledger;

public interface LedgerRepository extends JpaRepository<Ledger, Long> {

}
