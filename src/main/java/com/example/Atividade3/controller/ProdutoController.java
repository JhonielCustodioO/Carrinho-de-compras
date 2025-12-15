package com.example.Atividade3.controller;

import com.example.Atividade3.model.entity.Produto;
import com.example.Atividade3.model.repository.ProdutoRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Transactional
@Controller
@RequestMapping("produtos")
public class ProdutoController {

    @Autowired
    ProdutoRepository produtoRepository;

    @Controller
    public class HomeController {
        @GetMapping("/")
        public String home() {
            return "redirect:/produtos/list";
        }
    }


    @GetMapping("/form")
    public ModelAndView formProduto(Produto produto) {
        ModelAndView model = new ModelAndView("produtos/form");
        return model;
    }

    @GetMapping("/list")
    public ModelAndView list(ModelMap model) {
        model.addAttribute("produtos", produtoRepository.produtos());
        return new ModelAndView("produtos/list");
    }

    @GetMapping("/filtro")
    public String filtro(@RequestParam(required = false) String nome, Model model) {
        List<Produto> produtos;

        if (nome == null || nome.trim().isEmpty()) {
            produtos = produtoRepository.produtos();
        } else {
            produtos = produtoRepository.findByNome(nome);
            if (produtos.isEmpty()) {
                produtos = produtoRepository.produtos();
            }
        }

        model.addAttribute("produtos", produtos);
        model.addAttribute("nome", nome);
        return "produtos/list";
    }

    @PostMapping("/save")
    public ModelAndView save(
            @Valid @ModelAttribute("produto") Produto produto,
            BindingResult result) {

        if (result.hasErrors()) {
            return new ModelAndView("produtos/form");
        }

        produtoRepository.save(produto);
        return new ModelAndView("redirect:/produtos/list");
    }

    @GetMapping("/edit/{id}")
    public ModelAndView edit(@PathVariable("id") Long id, ModelMap model) {
        model.addAttribute("produto", produtoRepository.buscaProduto(id));
        return new ModelAndView("produtos/form", model);
    }

    @PostMapping("/update")
    public ModelAndView update(
            @Valid @ModelAttribute("produto") Produto produto,
            BindingResult result) {

        if (result.hasErrors()) {
            return new ModelAndView("produtos/form");
        }

        produtoRepository.update(produto);
        return new ModelAndView("redirect:/produtos/list");
    }

    @GetMapping("/remove/{id}")
    public ModelAndView remove(@PathVariable Long id) {
        produtoRepository.remove(id);
        return new ModelAndView("redirect:/produtos/list");
    }
}
