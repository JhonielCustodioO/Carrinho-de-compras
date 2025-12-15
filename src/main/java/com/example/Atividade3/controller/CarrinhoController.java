package com.example.Atividade3.controller;

import com.example.Atividade3.model.entity.ItemVenda;
import com.example.Atividade3.model.entity.Pessoa;
import com.example.Atividade3.model.entity.Produto;
import com.example.Atividade3.model.entity.Venda;
import com.example.Atividade3.model.form.FinalizarVendaForm;
import com.example.Atividade3.model.repository.PessoaRepository;
import com.example.Atividade3.model.repository.ProdutoRepository;
import com.example.Atividade3.model.repository.VendaRepository;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Optional;

@Controller
@RequestMapping("/carrinho")
public class CarrinhoController {

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private PessoaRepository pessoaRepository;

    @Autowired
    private VendaRepository vendaRepository;

    private Venda getCarrinho(HttpSession session) {
        Venda carrinho = (Venda) session.getAttribute("carrinho");

        if (carrinho == null) {
            carrinho = new Venda();
            carrinho.setData(LocalDate.now());
            carrinho.setItens(new ArrayList<>());
            session.setAttribute("carrinho", carrinho);
            // garante qtCarrinho inicial
            session.setAttribute("qtCarrinho", 0);
        }

        return carrinho;
    }


    private int calcularQuantidadeItens(Venda carrinho) {
        if (carrinho == null || carrinho.getItens() == null) return 0;
        return carrinho.getItens().stream()
                .mapToInt(ItemVenda::getQuantidade)
                .sum();
    }

    @GetMapping
    public String verCarrinho(HttpSession session, ModelMap model) {

        Venda carrinho = getCarrinho(session);

        double total = carrinho.getItens().stream()
                .mapToDouble(i -> i.getValorUnitario() * i.getQuantidade())
                .sum();

        int qt = calcularQuantidadeItens(carrinho);
        session.setAttribute("qtCarrinho", qt);

        model.addAttribute("totalGeral", total);
        model.addAttribute("clientes", pessoaRepository.findAll());
        model.addAttribute("carrinho", carrinho);
        model.addAttribute("finalizarVendaForm", new FinalizarVendaForm());

        return "carrinho/carrinho";
    }

    @PostMapping("/add")
    public String addItem(@RequestParam Long produtoId,
                          @RequestParam int quantidade,
                          HttpSession session) {

        Venda carrinho = getCarrinho(session);
        Produto p = produtoRepository.buscaProduto(produtoId);

        Optional<ItemVenda> existente = carrinho.getItens().stream()
                .filter(i -> i.getProduto().getId().equals(produtoId))
                .findFirst();

        if (existente.isPresent()) {
            ItemVenda item = existente.get();
            item.setQuantidade(item.getQuantidade() + quantidade);
            item.setValorUnitario(p.getValor());
        } else {
            ItemVenda item = new ItemVenda();
            item.setProduto(p);
            item.setQuantidade(quantidade);
            item.setValorUnitario(p.getValor());
            item.setVenda(carrinho);
            carrinho.getItens().add(item);
        }


        session.setAttribute("carrinho", carrinho);
        session.setAttribute("qtCarrinho", calcularQuantidadeItens(carrinho));

        return "redirect:/produtos/list";
    }

    @GetMapping("/remove/{id}")
    public String removerItem(@PathVariable Long id, HttpSession session) {
        Venda carrinho = getCarrinho(session);
        carrinho.getItens().removeIf(i -> i.getProduto().getId().equals(id));

        session.setAttribute("carrinho", carrinho);
        session.setAttribute("qtCarrinho", calcularQuantidadeItens(carrinho));
        return "redirect:/carrinho";
    }

    @PostMapping("/atualizar/{id}")
    public String atualizar(@PathVariable Long id,
                            @RequestParam int quantidade,
                            HttpSession session) {

        Venda carrinho = getCarrinho(session);
        carrinho.getItens().forEach(i -> {
            if (i.getProduto().getId().equals(id)) {
                i.setQuantidade(quantidade);
            }
        });

        session.setAttribute("carrinho", carrinho);
        session.setAttribute("qtCarrinho", calcularQuantidadeItens(carrinho));
        return "redirect:/carrinho";
    }

    @PostMapping("/finalizar")
    public String finalizar(
            @Valid @ModelAttribute("finalizarVendaForm") FinalizarVendaForm form,
            BindingResult result,
            HttpSession session,
            ModelMap model
    ) {

        Venda carrinho = getCarrinho(session);

        if (result.hasErrors()) {

            model.addAttribute("totalGeral", carrinho.getTotal());
            model.addAttribute("clientes", pessoaRepository.findAll());
            model.addAttribute("carrinho", carrinho);

            return "carrinho/carrinho";
        }

        Pessoa cliente = pessoaRepository.findById(form.getClienteId());

        carrinho.setCliente(cliente);
        carrinho.getItens().forEach(i -> i.setVenda(carrinho));

        vendaRepository.save(carrinho);

        session.removeAttribute("carrinho");
        session.setAttribute("qtCarrinho", 0);

        return "redirect:/vendas/list";
    }

}
