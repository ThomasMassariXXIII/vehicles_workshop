package it.itsincom.persistence.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import it.itsincom.persistence.entity.Owner;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Map;
import java.util.Optional;

@ApplicationScoped
public class OwnerRepository implements PanacheRepositoryBase<Owner, Integer> {
    public Optional<Owner> findByTaxCode(String taxCode) {
        String query = "select o from Owner o where o.taxCode = :taxCode";
        return find(query, Map.of("taxCode", taxCode)).firstResultOptional();
    }
}
