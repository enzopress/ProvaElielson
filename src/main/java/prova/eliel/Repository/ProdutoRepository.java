package prova.eliel.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import prova.eliel.Model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
