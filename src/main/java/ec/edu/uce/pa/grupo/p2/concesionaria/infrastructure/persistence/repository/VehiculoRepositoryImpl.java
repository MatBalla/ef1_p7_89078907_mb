package ec.edu.uce.pa.grupo.p2.concesionaria.infrastructure.persistence.repository;

import java.util.List;
import java.util.function.Predicate;

import ec.edu.uce.pa.grupo.p2.concesionaria.domain.model.Vehiculo;
import ec.edu.uce.pa.grupo.p2.concesionaria.domain.repository.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

@ApplicationScoped
public class VehiculoRepositoryImpl implements VehiculoRepository{

    @Inject
    private EntityManager entityManager;

    @Override
    public void guardar(Vehiculo vehiculo) {
        this.entityManager.persist(vehiculo);
    }

    @Override
    public Vehiculo buscar(Integer id) {
        return this.entityManager.find(Vehiculo.class, id);
    }

    @Override
    public void actualizar(Vehiculo vehiculo) {
        this.entityManager.merge(vehiculo);
    }

    @Override
    public void borrar(Integer id) {
        Vehiculo vehiculo = this.buscar(id);
        if(vehiculo!= null){
            this.entityManager.remove(vehiculo);
        }

        
    }

    @Override
    public Vehiculo buscarPlaca(String placa) {
        //Query query = this.entityManager.createQuery("SELECT v FROM Vehiculo v WHERE v.placa = :placa");
        //query.setParameter("placa", placa);
        //return (Vehiculo)query.getSingleResult();
        return null;

    }

    @Override
    public List<Vehiculo> consultaPrecio(Double precio) {
        //TypedQuery<Vehiculo> query = this.entityManager.createNativeQuery("SELECT * FROM vehiculos v WHERE v.vehi_precio > :precio");
        //query.setParameter("precio", precio);

        //return query.getResultList();
        return null;
    }
        

    @Override
    public List<Vehiculo> consultaVehiculos() {
        CriteriaBuilder builder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Vehiculo> criteria = builder.createQuery(Vehiculo.class);
        Root<Vehiculo> tabla = criteria.from(Vehiculo.class);
        //Predicate condicion = builder.all(criteria);

        return null;


        
    }

}
