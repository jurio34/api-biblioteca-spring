package br.com.goat.library.emprestimo;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface IEmprestimoRepository extends JpaRepository<EmprestimoModel, UUID> {
    List<EmprestimoModel> findByUserId(UUID userId);
    List<EmprestimoModel> findByUserIdAndDataDevolucaoIsNull(UUID userId);

    EmprestimoModel findByBookIdAndDataDevolucaoIsNull(UUID idBook);
    EmprestimoModel findByBookIdAndUserIdAndDataDevolucaoIsNull(UUID idBook, UUID idUser);
    
}
