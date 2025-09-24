package org.example.tpo_04_t2.infrastructure;

import org.example.tpo_04_t2.domain.Article;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ArticleRepository extends CrudRepository<Article, Long> {

    List<Article> findAll();
    Optional<Article> findByTitle(String title);
    List<Article> findAllByAuthorEmail(String email);
}
