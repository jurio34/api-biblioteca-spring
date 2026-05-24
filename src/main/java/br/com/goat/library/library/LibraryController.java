package br.com.goat.library.library;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/library")
public class LibraryController {
    
    @Autowired
    private ILibraryRepository libraryRepository;

    @PostMapping("/")
    public LibraryModel create(@RequestBody LibraryModel libraryModel){
        var book = this.libraryRepository.save(libraryModel);
        return book;
    }

@GetMapping("/")
    public List<LibraryModel> listAll() {
        return libraryRepository.findAll();
    }

   @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable UUID id) {
    
    var book = libraryRepository.findById(id);

     if (book.isEmpty()) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Livro não encontrado.");
        }

    libraryRepository.deleteById(id);
    return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity update(@PathVariable UUID id, @RequestBody LibraryModel libraryModel) {
    
        var book = libraryRepository.findById(id).orElse(null);

        if (book == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Livro não encontrado.");
        }

        BeanUtils.copyProperties(libraryModel, book, "id");

    
        var updatedBook = libraryRepository.save(book);

    return ResponseEntity.ok(updatedBook);
    }
}
