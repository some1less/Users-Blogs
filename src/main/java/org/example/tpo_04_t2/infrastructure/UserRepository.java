package org.example.tpo_04_t2.infrastructure;

import org.example.tpo_04_t2.domain.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends CrudRepository<User, Long>{

    List<User> findAll();
    Optional<User> findByEmail(String email);
    List<User> findAllByEmail(String email);

}
