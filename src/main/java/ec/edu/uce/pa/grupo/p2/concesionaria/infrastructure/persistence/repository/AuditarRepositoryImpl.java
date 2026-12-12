package ec.edu.uce.pa.grupo.p2.concesionaria.infrastructure.persistence.repository;

import java.util.List;

import ec.edu.uce.pa.grupo.p2.concesionaria.domain.model.Auditar;
import ec.edu.uce.pa.grupo.p2.concesionaria.domain.repository.AuditarRepository;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import jakarta.persistence.EntityManager;

@Singleton
public class AuditarRepositoryImpl implements AuditarRepository{
    @Inject
    private EntityManager entityManager;

    @Override
    public void guardar(Auditar auditar) {
        this.entityManager.persist(auditar);
    }

    @Override
    public List<Auditar> verTodo() {
        return this.entityManager.createQuery("SELECT a FROM Auditar a").getResultList();
    }

}
