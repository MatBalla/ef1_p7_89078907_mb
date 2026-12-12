package ec.edu.uce.pa.grupo.p2.concesionaria.application;

import java.util.List;

import ec.edu.uce.pa.grupo.p2.concesionaria.domain.model.Auditar;
import ec.edu.uce.pa.grupo.p2.concesionaria.domain.repository.AuditarRepository;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;

@Singleton
public class AuditarService {
    @Inject
    private AuditarRepository auditarRepository;

    public void guardar(Auditar auditar){
        this.auditarRepository.guardar(auditar);
    }

    public List<Auditar> todo(){
        return this.auditarRepository.verTodo();
    }
}
