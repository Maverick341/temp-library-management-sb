package com.library.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.library.entities.Book;
import com.library.entities.Category;
import com.library.entities.Status;

public interface BookRepository extends JpaRepository<Book, Long> {
//	@EntityGraph(attributePaths = "publisher")
    List<Book> findByCategoryAndStatus(Category category, Status status);
	
	@Modifying
    @Query("DELETE FROM Book b WHERE b.publisher.id = :publisherId AND b.status = :status")
    int deleteByPublisherIdAndStatus(@Param("publisherId") Long publisherId,
                                     @Param("status") Status status);
	
	Optional<Book> findByPublisherIdAndTitle(Long publisherId, String title);
}
