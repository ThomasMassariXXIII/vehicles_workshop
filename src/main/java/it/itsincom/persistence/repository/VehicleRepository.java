package it.itsincom.persistence.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import it.itsincom.persistence.entity.Vehicle;
import jakarta.enterprise.context.ApplicationScoped;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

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

    public Optional<Vehicle> findByLicensePlate(String licensePlate){
        String query = "select v from Vehicle v " +
                       "where v.licensePlate = :licensePlate";
        return find(query, Map.of("licensePlate", licensePlate)).firstResultOptional();
    }

    public List<Vehicle> findInWorkshopOnDate(LocalDate date){
        LocalDateTime startOfTheDay = date.atStartOfDay();
        LocalDateTime endOfTheDay = date.plusDays(1).atStartOfDay();

        String query = "select v from Vehicle v " +
                "where exists (" +
                "select 1 from Service s " +
                "where s.vehicle = v " +
                "and s.arrivedAt < :endOfTheDay " +
                "and (s.deliveredAt is null or s.deliveredAt >= :startOfTheDay)" +
                ")";
        return find(query, Map.of("startOfTheDay", startOfTheDay, "endOfTheDay", endOfTheDay)).list();
    }
}
