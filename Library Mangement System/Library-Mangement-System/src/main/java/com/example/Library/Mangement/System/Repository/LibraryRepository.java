package com.example.Library.Mangement.System.Repository;
import com.example.Library.Mangement.System.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LibraryRepository extends JpaRepository<Book,Long> {


}
