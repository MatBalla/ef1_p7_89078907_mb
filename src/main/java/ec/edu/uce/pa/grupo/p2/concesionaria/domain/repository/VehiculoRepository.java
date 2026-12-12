package ec.edu.uce.pa.grupo.p2.concesionaria.domain.repository;

import java.util.List;

import ec.edu.uce.pa.grupo.p2.concesionaria.domain.model.Vehiculo;

public interface VehiculoRepository {

    public void guardar(Vehiculo vehiculo);

    public Vehiculo buscar(Integer id);

    public void actualizar(Vehiculo vehiculo);

    public void borrar(Integer id);

    //
    public Vehiculo buscarPlaca(String placa);

    public List<Vehiculo> consultaPrecio(Double precio);

    public List<Vehiculo> consultaVehiculos();

}
