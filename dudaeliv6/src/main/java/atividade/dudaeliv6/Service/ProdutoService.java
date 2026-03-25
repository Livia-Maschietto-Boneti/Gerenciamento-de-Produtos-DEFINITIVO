package atividade.dudaeliv6.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import atividade.dudaeliv6.Model.ProdutoModel;
import atividade.dudaeliv6.Repository.ProdutoRepository;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository repository;

    public ProdutoModel criar(ProdutoModel produto){
        return repository.save(produto);
    }

    public List<ProdutoModel> listar(){
        return repository.findAll();
    }

    public ProdutoModel buscar(Long id){
        return repository.findById(id).orElse(null);
    }

    public void deletar(Long id){
        repository.deleteById(id);
    }
}