package com.example.Atividade3.model.repository;

import com.example.Atividade3.model.entity.Venda;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
@Transactional
public class VendaRepository {

    @PersistenceContext
    private EntityManager em;

    public List<Venda> findAll() {
        return em.createQuery("from Venda", Venda.class).getResultList();
    }

    public Venda findById(Long id) {
        return em.find(Venda.class, id);
    }

    public List<Venda> findByData(LocalDate data) {
        return em.createQuery("from Venda v where v.data = :data", Venda.class)
                .setParameter("data", data)
                .getResultList();
    }

    public List<Venda> findByClienteNome(String nome) {
        return em.createQuery(
                        "from Venda v where lower(v.cliente.nome) like :nome", Venda.class)
                .setParameter("nome", "%" + nome.toLowerCase() + "%")
                .getResultList();
    }

    public void save(Venda venda) {
        em.persist(venda);
    }

    public Venda saveOrUpdate(Venda venda) {
        return em.merge(venda);
    }

    public void remove(Long id) {
        Venda v = findById(id);
        if (v != null) em.remove(v);
    }
    public List<Venda> findByClienteId(Long clienteId) {
        return em.createQuery("from Venda v where v.cliente.id = :id", Venda.class)
                .setParameter("id", clienteId)
                .getResultList();
    }

}
