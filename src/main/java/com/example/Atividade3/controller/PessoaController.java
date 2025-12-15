package com.example.Atividade3.controller;

import com.example.Atividade3.model.entity.Pessoa;
import com.example.Atividade3.model.entity.PessoaFisica;
import com.example.Atividade3.model.entity.PessoaJuridica;
import com.example.Atividade3.model.repository.PessoaRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/pessoas")
public class PessoaController {

    @Autowired
    private PessoaRepository pessoaRepository;


    @GetMapping("/form-fisica")
    public String formFisica(Model model) {
        model.addAttribute("pessoaFisica", new PessoaFisica());
        return "pessoas/form-fisica";
    }

    @GetMapping("/form-juridica")
    public String formJuridica(Model model) {
        model.addAttribute("pessoaJuridica", new PessoaJuridica());
        return "pessoas/form-juridica";
    }


    @PostMapping("/save-fisica")
    public String saveFisica(
            @Valid @ModelAttribute PessoaFisica pessoaFisica,
            BindingResult result,
            RedirectAttributes attributes
    ) {
        if (result.hasErrors()) {
            return "pessoas/form-fisica";
        }

        pessoaRepository.save(pessoaFisica);
        attributes.addFlashAttribute("sucesso", "Registro Salvo com Sucesso!");
        return "redirect:/pessoas/list";
    }


    @PostMapping("/save-juridica")
    @Transactional
    public String saveJuridica(
            @Valid @ModelAttribute PessoaJuridica pessoaJuridica,
            BindingResult result
    ) {
        if (result.hasErrors()) {
            return "pessoas/form-juridica";
        }

        pessoaRepository.save(pessoaJuridica);
        return "redirect:/pessoas/list";
    }


    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("pessoas", pessoaRepository.findAll());
        return "pessoas/list";
    }


    @GetMapping("/filtro")
    public String list(
            @RequestParam(required = false) String nome,
            Model model
    ) {
        List<Pessoa> pessoas;

        if (nome == null || nome.trim().isEmpty()) {
            pessoas = pessoaRepository.findAll();
        } else {
            pessoas = pessoaRepository.findByNome(nome);

            if (pessoas.isEmpty()) {
                pessoas = pessoaRepository.findAll();
            }
        }

        model.addAttribute("pessoas", pessoas);
        model.addAttribute("nome", nome);

        return "pessoas/list";
    }
}
