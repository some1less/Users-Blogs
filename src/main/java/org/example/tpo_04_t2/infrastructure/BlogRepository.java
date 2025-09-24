package org.example.tpo_04_t2.infrastructure;

import org.example.tpo_04_t2.domain.Blog;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BlogRepository extends CrudRepository<Blog, Long> {

    List<Blog> findAll();
    Optional<Blog> findByName(String name);
    List<Blog> findAllByManagerEmail(String email);

//    Blog save(Blog article);
//    void deleteById(Long id);

}
