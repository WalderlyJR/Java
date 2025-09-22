package com.walderly.petz.Controller;

import com.walderly.petz.Repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

    @Autowired
    private ProdutoRepository repository;

    @GetMapping("/")
    public String index() {
        return "index"; // inicial
    }

    @GetMapping("/login")
    public String login() {
        return "login"; // login
    }

    @GetMapping("/cadastro")
    public String cadastro() {
        return "cadastro"; // cadastro
    }

    @GetMapping("/produtos/view")
    public String produtos(Model model) {
        model.addAttribute("produtos", repository.findAll());
        return "produtos";
    }

    @GetMapping("/compra")
    public String compra() {
        return "compra"; // compra.html
    }
}
