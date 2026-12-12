package ec.edu.uce.pa.grupo.p2.concesionaria.domain.model;

import java.time.LocalDate;

import jakarta.inject.Singleton;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Singleton
@Table(name="auditorias")
public class Auditar {
    @Id
    @SequenceGenerator(name="seq_auditoria", sequenceName = "seq_auditoria", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_auditoria")
    @Column(name="audi_id")
    private Integer id;

    @Column(name="audi_nombre_metodo")
    private String nombreMetodo;

    @Column(name ="audi_fecha_ejecucion")
    private LocalDate fechaEjecucion;

    @Column(name="audi_tiempo_ejecucion_ms")
    private Long tiempoEjecucion;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombreMetodo() {
        return nombreMetodo;
    }

    public void setNombreMetodo(String nombreMetodo) {
        this.nombreMetodo = nombreMetodo;
    }

    public LocalDate getFechaEjecucion() {
        return fechaEjecucion;
    }

    public void setFechaEjecucion(LocalDate fechaEjecucion) {
        this.fechaEjecucion = fechaEjecucion;
    }

    public Long getTiempoEjecucion() {
        return tiempoEjecucion;
    }

    public void setTiempoEjecucion(Long tiempoEjecucion) {
        this.tiempoEjecucion = tiempoEjecucion;
    }

    @Override
    public String toString() {
        return "AuditoriaInterceptor [id=" + id + ", nombreMetodo=" + nombreMetodo + ", fechaEjecucion="
                + fechaEjecucion + ", tiempoEjecucion=" + tiempoEjecucion + "]";
    }

}
