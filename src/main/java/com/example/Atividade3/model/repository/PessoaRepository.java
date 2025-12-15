package com.example.Atividade3.model.repository;

import com.example.Atividade3.model.entity.Pessoa;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class PessoaRepository {

    @PersistenceContext
    private EntityManager em;
    public List<Pessoa> findByNome(String nome) {
        Query q = em.createQuery("""
        SELECT p FROM Pessoa p
        WHERE LOWER(CONCAT(p.nome, p.razaoSocial)) LIKE :filtro
    """);
        q.setParameter("filtro", "%" + nome.toLowerCase() + "%");
        return q.getResultList();
    }



    public void save(Pessoa pessoa) {
        em.persist(pessoa);
    }

    public List<Pessoa> findAll() {
        Query query = em.createQuery("FROM Pessoa");
        return query.getResultList();
    }

    public Pessoa findById(Long id) {
        return em.find(Pessoa.class, id);
    }
}
