package ec.edu.uce.pa.grupo.p2;

import java.time.LocalDate;

import ec.edu.uce.pa.grupo.p2.concesionaria.application.AuditarService;
import ec.edu.uce.pa.grupo.p2.concesionaria.application.VehiculoService;
import ec.edu.uce.pa.grupo.p2.concesionaria.domain.model.Vehiculo;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication{

    @Inject
    private VehiculoService vehiculoService;

    @Inject 
    private AuditarService auditarService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("Creado quarkus");

        Vehiculo vehiculo = new Vehiculo();
        vehiculo.setMarca("Chevrolet");
        vehiculo.setPlaca("PCB-432");
        vehiculo.setAnio(2022);
        vehiculo.setFechaRegistro(LocalDate.of(2022, 11, 11));
        vehiculo.setPrecio(10.000);
        this.vehiculoService.guardar(vehiculo);


        this.vehiculoService.buscar(1);

        vehiculo.setPrecio(15.000);
        this.vehiculoService.actualizar(vehiculo);

        this.vehiculoService.borrar(2);


        this.vehiculoService.buscarPlaca("PBU-123");
        System.out.println(this.auditarService.todo().toString());
        

        



        return 0;
    }

}
