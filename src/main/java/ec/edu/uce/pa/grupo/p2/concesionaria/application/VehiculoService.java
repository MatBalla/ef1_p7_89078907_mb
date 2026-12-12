package ec.edu.uce.pa.grupo.p2.concesionaria.application;

import java.util.List;

import ec.edu.uce.pa.grupo.p2.concesionaria.domain.model.Vehiculo;
import ec.edu.uce.pa.grupo.p2.concesionaria.domain.repository.VehiculoRepository;
import ec.edu.uce.pa.grupo.p2.concesionaria.infrastructure.interceptors.Auditoria;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoService {

    @Inject
    private VehiculoRepository vehiculoRepository;

    @Auditoria
    public void guardar(Vehiculo vehiculo){
        this.vehiculoRepository.guardar(vehiculo);
    }

    @Auditoria
    public Vehiculo buscar(Integer id){
        return this.vehiculoRepository.buscar(id);
    }

    @Auditoria
    public void actualizar(Vehiculo vehiculo){
        this.vehiculoRepository.actualizar(vehiculo);
    }

    @Auditoria
    public void borrar(Integer id){
        this.vehiculoRepository.borrar(id);
    }

    public Vehiculo buscarPlaca(String placa){
        return this.vehiculoRepository.buscarPlaca(placa);
    }

    public List<Vehiculo> consultaPrecio(Double precio){
        return this.vehiculoRepository.consultaPrecio(precio);
    }

    public List<Vehiculo> consultaVehiculo(){
        return this.consultaVehiculo();
    }

}
