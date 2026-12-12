package ec.edu.uce.pa.grupo.p2.concesionaria.infrastructure.interceptors;

import java.time.LocalDate;

import ec.edu.uce.pa.grupo.p2.concesionaria.application.AuditarService;
import ec.edu.uce.pa.grupo.p2.concesionaria.domain.model.Auditar;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Interceptor
@Auditoria
@Priority(Interceptor.Priority.APPLICATION)
public class AuditoriaInterceptor {
    @Inject
    private AuditarService auditarService;
    

    @AroundInvoke
    public Object auditar(InvocationContext context) throws Exception{
        LocalDate fecha = LocalDate.now();
        Long tiempo = System.currentTimeMillis();

        Object resultado = context.proceed();

        Long tiempoFinal = System.currentTimeMillis()-tiempo;

        Auditar auditar = new Auditar();
        auditar.setNombreMetodo(context.getMethod().getName());
        auditar.setFechaEjecucion(fecha);
        auditar.setTiempoEjecucion(tiempoFinal);
        auditarService.guardar(auditar);


        return resultado;


    }
    

}
