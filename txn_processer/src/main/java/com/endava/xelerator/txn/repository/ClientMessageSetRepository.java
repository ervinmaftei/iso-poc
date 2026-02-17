package com.endava.xelerator.txn.repository;

import com.endava.xelerator.txn.entity.ClientMessageSet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClientMessageSetRepository extends JpaRepository<ClientMessageSet, Long> {

    List<ClientMessageSet> findByClientId(String clientId);

    Optional<ClientMessageSet> findByClientIdAndVersion(String clientId, String version);

    Optional<ClientMessageSet> findByClientIdAndActiveTrue(String clientId);
}
