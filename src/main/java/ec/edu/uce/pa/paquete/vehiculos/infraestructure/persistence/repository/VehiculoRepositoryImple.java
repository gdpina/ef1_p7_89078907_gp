package ec.edu.uce.pa.paquete.vehiculos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.paquete.vehiculos.domain.model.Vehiculo;
import ec.edu.uce.pa.paquete.vehiculos.domain.repository.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class VehiculoRepositoryImple implements VehiculoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void created(Vehiculo vehiculo) {
        this.entityManager.persist(vehiculo);
    }

    @Override
    public Optional<Vehiculo> read(Integer Id) {
        Vehiculo vehiculo = this.entityManager.find(Vehiculo.class, Id);
        return Optional.ofNullable(vehiculo);
    }

    @Override
    public void update(Vehiculo vehiculo) {
        this.entityManager.merge(vehiculo);
    }

    @Override
    public void delete(Integer id) {
       Optional<Vehiculo> vehiculo = this.read(id);
       vehiculo.ifPresent(this.entityManager::remove);

}

    @Override
    public Optional<Vehiculo> readByPlaca(String placa) {
        TypedQuery<Vehiculo> query = this.entityManager.createQuery("SELECT v FROM Vehiculo v WHERE v.placa = :placa", Vehiculo.class);
        query.setParameter("placa", placa);
        Vehiculo vehiculo = null;
        if (!query.getResultList().isEmpty()) {
            vehiculo = query.getResultList().get(0);
        }
        return Optional.ofNullable(vehiculo);
    }

    @Override
    public List<Vehiculo> readByPrecioMayor(Double precio) {
        TypedQuery<Vehiculo> query = this.entityManager.createNativeQuery("SELECT * FROM vehiculos v WHERE v.vehi_precio > :precio",Vehiculo.class);
         query.setParameter("precio", precio);
         return query.getResultList();
    }



}
