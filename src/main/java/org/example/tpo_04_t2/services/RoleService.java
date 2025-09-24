package org.example.tpo_04_t2.services;

import org.example.tpo_04_t2.domain.Role;
import org.example.tpo_04_t2.exceptions.ResourceNotFoundException;
import org.example.tpo_04_t2.infrastructure.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    public Optional<Role> getRoleById(Long id) {
        return roleRepository.findById(id);
    }

    public Optional<Role> getRoleByName(String name) {
        return roleRepository.findByName(name);
    }

    public List<Role> getAllRolesByAuthorEmail(String email) {
        return roleRepository.findAllByUsers_Email(email);
    }

    public Role addRole(Role role) {
        return roleRepository.save(role);
    }

    public Role updateRole(Long id, Role role) {
        return roleRepository.findById(id)
                .map(role1 -> {
                    role1.setName(role.getName());
                    System.out.println("Role with id " + id + " has been updated!");
                    return roleRepository.save(role1);
                }).orElseThrow(() -> new ResourceNotFoundException("Role with id " + id + " not found"));
    }

    public void deleteRole(Long id) {
        if (!roleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Role with id " + id + " not found");
        }
        System.out.println("Role with id " + id + " has been deleted!");
        roleRepository.deleteById(id);
    }

}
