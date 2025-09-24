package org.example.tpo_04_t2.services;

import org.example.tpo_04_t2.domain.Blog;
import org.example.tpo_04_t2.exceptions.ResourceNotFoundException;
import org.example.tpo_04_t2.infrastructure.BlogRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BlogService {

    private final BlogRepository blogRepository;

    public BlogService(BlogRepository blogRepository) {
        this.blogRepository = blogRepository;
    }

    public List<Blog> getAllBlogs() {
        return blogRepository.findAll();
    }

    public Optional<Blog> getBlogById(Long id) {
        return blogRepository.findById(id);
    }

    public Optional<Blog> getBlogByName(String name) {
        return blogRepository.findByName(name);
    }

    public List<Blog> getAllBlogsByManagerEmail(String email) {
        return blogRepository.findAllByManagerEmail(email);
    }

    public Blog addBlog(Blog blog) {
        return blogRepository.save(blog);
    }

    public Blog updateBlog(Long id, Blog blog) {
        return blogRepository.findById(id)
                .map(blog1 -> {
                    blog1.setName(blog.getName());
                    blog1.setManager(blog.getManager());
                    System.out.println("Blog with id " + id + " has been updated!");
                    return blogRepository.save(blog1);
                }).orElseThrow(() -> new ResourceNotFoundException("Blog with id " + id + " not found!"));
    }

    public void deleteBlog(Long id) {
        if (!blogRepository.existsById(id)) {
            throw new ResourceNotFoundException("Blog with id " + id + " not found!");
        }
        System.out.println("Blog with id " + id + " has been deleted!");
        blogRepository.deleteById(id);
    }



}
