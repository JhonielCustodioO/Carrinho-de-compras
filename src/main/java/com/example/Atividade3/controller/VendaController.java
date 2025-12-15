package com.example.Atividade3.controller;

import com.example.Atividade3.model.entity.Venda;
import com.example.Atividade3.model.repository.VendaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Controller
public class VendaController {

    @Autowired
    private VendaRepository vendaRepository;

    @GetMapping("/vendas/list")
    public ModelAndView list(ModelMap model) {
        model.addAttribute("vendas", vendaRepository.findAll());
        return new ModelAndView("vendas/list", model);
    }

    @GetMapping("/vendas/detail/{id}")
    public ModelAndView detail(@PathVariable Long id, ModelMap model) {
        Venda venda = vendaRepository.findById(id);
        if (venda == null) {
            return new ModelAndView("redirect:/vendas/list");
        }
        model.addAttribute("venda", venda);
        return new ModelAndView("vendas/details", model);
    }

    @GetMapping("/vendas/filtrar")
    public ModelAndView filtrar(
            @RequestParam(required = false) String tipo,
            @RequestParam(required = false) String valor
    ) {
        List<Venda> vendas;

        if (tipo == null || valor == null || valor.isBlank()) {
            vendas = vendaRepository.findAll();
        } else {
            switch (tipo) {
                case "data":
                    LocalDate data = parseDataFlex(valor);
                    vendas = (data != null)
                            ? vendaRepository.findByData(data)
                            : vendaRepository.findAll();
                    break;

                case "cliente":
                    vendas = vendaRepository.findByClienteNome(valor);
                    break;

                case "id":
                    try {
                        Long id = Long.parseLong(valor);
                        Venda venda = vendaRepository.findById(id);
                        vendas = (venda != null)
                                ? List.of(venda)
                                : vendaRepository.findAll();
                    } catch (Exception e) {
                        vendas = vendaRepository.findAll();
                    }
                    break;

                default:
                    vendas = vendaRepository.findAll();
            }
        }

        ModelAndView mv = new ModelAndView("vendas/list");
        mv.addObject("vendas", vendas);
        mv.addObject("tipo", tipo);
        mv.addObject("valor", valor);

        return mv;
    }

    private LocalDate parseDataFlex(String valor) {
        if (valor == null || valor.isBlank()) return null;

        String[] formatos = {"dd/MM/yyyy", "dd-MM-yyyy", "ddMMyyyy"};

        for (String f : formatos) {
            try {
                return LocalDate.parse(valor, DateTimeFormatter.ofPattern(f));
            } catch (Exception ignored) {}
        }

        try {
            return LocalDate.parse(valor);
        } catch (Exception ignored) {}

        return null;
    }

}
