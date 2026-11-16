package it.itsincom.persistence.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import it.itsincom.persistence.entity.Service;
import jakarta.enterprise.context.ApplicationScoped;


@ApplicationScoped
public class ServiceRepository implements PanacheRepositoryBase<Service, Integer> {

}
