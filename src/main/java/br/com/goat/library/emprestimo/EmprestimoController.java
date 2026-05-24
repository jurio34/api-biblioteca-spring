package br.com.goat.library.emprestimo;



import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/emprestimos")

public class EmprestimoController {
    @Autowired
    private EmprestimoService emprestimoService;
    @Autowired
    private IEmprestimoRepository emprestimoRepository;

  @PostMapping("/realizar/{idBook}")
public ResponseEntity create(@PathVariable UUID idBook, HttpServletRequest request) {
    try {
        // Agora o Filtro já "carimbou" o ID aqui dentro!
        var idUser = (UUID) request.getAttribute("idUser");

        // Se o filtro estiver certo, idUser não será nulo
        var resultado = this.emprestimoService.realizarEmprestimo(idBook, idUser);

        return ResponseEntity.status(HttpStatus.CREATED).body(resultado);
    } catch (RuntimeException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}

   
    @PutMapping("/devolver/{idBook}")
    public ResponseEntity update(@PathVariable UUID idBook, HttpServletRequest request) {
        try {
            var idUser = (UUID) request.getAttribute("idUser");

            
            var resultado = this.emprestimoService.devolver(idBook, idUser);

            
            return ResponseEntity.ok(resultado);
            
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
    @GetMapping("/meus-emprestimos")
public ResponseEntity<List<EmprestimoModel>> listMyLoans(HttpServletRequest request) {
    var idUser = (UUID) request.getAttribute("idUser");
    var lista = emprestimoRepository.findByUserId(idUser);
    
    if (lista.isEmpty()) {
        return ResponseEntity.noContent().build(); 
    }
    
    return ResponseEntity.ok(lista);
}
}

