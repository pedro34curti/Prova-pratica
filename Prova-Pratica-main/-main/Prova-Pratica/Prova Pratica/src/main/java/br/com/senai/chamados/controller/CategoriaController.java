package br.com.senai.chamados.controller;

import br.com.senai.chamados.dto.CategoriaRequest;
import br.com.senai.chamados.dto.CategoriaResponse;
import br.com.senai.chamados.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {
    private final CategoriaService service;

    public CategoriaController(CategoriaService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoriaResponse cadastrar(@RequestBody @Valid CategoriaRequest dados) {
        return service.cadastrar(dados);
    }

    @GetMapping
    public List<CategoriaResponse> listar() {
        return service.listar();
    }
}
