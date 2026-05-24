package br.com.goat.library.emprestimo;

import java.time.LocalDateTime;
import java.util.UUID;

import br.com.goat.library.library.LibraryModel;
import br.com.goat.library.user.UserModel;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;

import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "tb_emprestimos")
public class EmprestimoModel {

    @Id
    @GeneratedValue(generator = "UUID")
    private UUID id;

   
    @ManyToOne
    @JoinColumn(name = "id_user")
    private UserModel user;

    
    @ManyToOne
    @JoinColumn(name = "id_book")
    private LibraryModel book;

    private LocalDateTime dataEmprestimo;
    private LocalDateTime dataDevolucao;
}