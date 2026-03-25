package atividade.dudaeliv6.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import atividade.dudaeliv6.Model.ProdutoModel;

public interface ProdutoRepository extends JpaRepository<ProdutoModel, Long> {

}