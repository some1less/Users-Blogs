package org.example.tpo_04_t2.infrastructure;

import org.example.tpo_04_t2.domain.Role;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RoleRepository extends CrudRepository<Role, Long> {

    List<Role> findAll();
    Optional<Role> findByName(String name);
    List<Role> findAllByUsers_Email(String email);

}
