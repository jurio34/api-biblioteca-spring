package br.com.goat.library.library;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ILibraryRepository extends JpaRepository <LibraryModel, UUID> {

    

    
}
