package com.example.Atividade3.model.repository;

import com.example.Atividade3.model.entity.Produto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
@Transactional
public class ProdutoRepository {

    @PersistenceContext
    private EntityManager em;

    public void save(Produto produto){
        em.persist(produto);
    }

    public List<Produto> produtos(){
        return em.createQuery("from Produto", Produto.class).getResultList();
    }

    public Produto buscaProduto(Long id){
        return em.find(Produto.class, id);
    }

    public void remove(Long id){
        Query q = em.createQuery("DELETE FROM ItemVenda iv WHERE iv.produto.id = :id");
        q.setParameter("id", id);
        q.executeUpdate();

        Produto p = em.find(Produto.class, id);
        if(p != null){
            em.remove(p);
        }
    }

    public void update(Produto produto){
        em.merge(produto);
    }
    public List<Produto> findByNome(String nome) {
        String filtro = "%" + nome.toLowerCase() + "%";
        return em.createQuery("from Produto p where lower(p.descricao) like :filtro", Produto.class)
                .setParameter("filtro", filtro)
                .getResultList();
    }



}
