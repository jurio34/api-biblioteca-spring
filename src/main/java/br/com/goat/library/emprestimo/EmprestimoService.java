package br.com.goat.library.emprestimo;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.goat.library.library.ILibraryRepository;
import br.com.goat.library.user.IUserRepository;



@Service
public class EmprestimoService {
    @Autowired
    private IEmprestimoRepository emprestimoRepository;
    @Autowired
    private IUserRepository userRepository;
    @Autowired
    private ILibraryRepository libraryRepository;

   public EmprestimoModel realizarEmprestimo(UUID idBook, UUID idUser) {
       
        var livroOcupado = emprestimoRepository.findByBookIdAndDataDevolucaoIsNull(idBook);
        if (livroOcupado != null) {
            throw new RuntimeException("Livro já está emprestado!");
        }
        var user = userRepository.findById(idUser)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        
        var book = libraryRepository.findById(idBook)
                .orElseThrow(() -> new RuntimeException("Livro não encontrado"));

        var emprestimo = new EmprestimoModel();
        emprestimo.setUser(user);
        emprestimo.setBook(book);
        emprestimo.setDataEmprestimo(LocalDateTime.now());

        return emprestimoRepository.save(emprestimo);
    }
    public EmprestimoModel devolver(UUID idBook, UUID idUser) {
    var emprestimo = emprestimoRepository.findByBookIdAndUserIdAndDataDevolucaoIsNull(idBook, idUser);
    
    if (emprestimo == null) {
        throw new RuntimeException("Empréstimo não encontrado.");
    }

    
    LocalDateTime dataMaximaPermitida = emprestimo.getDataEmprestimo().plusDays(30);
    LocalDateTime dataHoje = LocalDateTime.now();

    if (dataHoje.isAfter(dataMaximaPermitida)) {
        
        System.out.println("Alerta: Livro devolvido com atraso!");
    }
    emprestimo.setDataDevolucao(dataHoje); 
    
    return emprestimoRepository.save(emprestimo);
    }
}
