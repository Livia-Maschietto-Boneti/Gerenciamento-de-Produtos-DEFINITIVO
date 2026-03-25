package atividade.dudaeliv6.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import atividade.dudaeliv6.Model.ProdutoModel;
import atividade.dudaeliv6.Service.ProdutoService;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @PostMapping
    public ProdutoModel criar(@RequestBody ProdutoModel produto){
        return produtoService.criar(produto);
    }

    @GetMapping
    public List<ProdutoModel> listar(){
        return produtoService.listar();
    }

    @GetMapping("/{id}")
    public ProdutoModel buscar(@PathVariable Long id){
        return produtoService.buscar(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        produtoService.deletar(id);
    }
}