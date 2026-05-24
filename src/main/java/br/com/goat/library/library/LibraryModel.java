package br.com.goat.library.library;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "tb_books")
public class LibraryModel {
    
    @Id
    @GeneratedValue(generator = "UUID")
    private UUID id;

    private String titulo;
    private String autor;

    @Column(unique = true, length = 20)
    private String isbn;

    private Integer anoPublicacao;
    private String categoria;
}
