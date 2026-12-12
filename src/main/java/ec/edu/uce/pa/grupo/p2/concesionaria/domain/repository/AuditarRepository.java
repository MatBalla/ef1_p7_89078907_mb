package ec.edu.uce.pa.grupo.p2.concesionaria.domain.repository;

import java.util.List;

import ec.edu.uce.pa.grupo.p2.concesionaria.domain.model.Auditar;

public interface AuditarRepository {

    public void guardar(Auditar auditar);

    public List<Auditar> verTodo();

}
