package it.itsincom.persistence.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import it.itsincom.persistence.entity.Service;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Map;


@ApplicationScoped
public class ServiceRepository implements PanacheRepositoryBase<Service, Integer> {
    public List<Service> findByLicensePlate(String licensePlate) {
        String query = "select s from Service s where s.vehicle.licensePlate = :licensePlate";
        return find(query, Map.of("licensePlate", licensePlate)).list();
    }
}
