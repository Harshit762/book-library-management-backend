package org.springbootbooklibrarymanagement.repository;

import org.springbootbooklibrarymanagement.entity.Books;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BooksRepository extends JpaRepository<Books, Integer> {

	
}
