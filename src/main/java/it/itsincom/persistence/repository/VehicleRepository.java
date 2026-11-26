package it.itsincom.persistence.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import it.itsincom.persistence.entity.Vehicle;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class VehicleRepository implements PanacheRepositoryBase<Vehicle, Integer> {
    // pick up vehicles that have at least a service active
    public List<Vehicle> findInWorkshop(){
        String query = "select v from Vehicle v " +
                "where exists(" +
                "select 1 from Service s " +
                "where s.vehicle = v " +
                "and s.deliveredAt is null " +
                "and s.status <> 'ritirato')";
        return find(query).list();
    }
}
