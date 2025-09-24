package org.example.tpo_04_t2.controllers;

import org.example.tpo_04_t2.domain.Article;
import org.example.tpo_04_t2.domain.Blog;
import org.example.tpo_04_t2.domain.Role;
import org.example.tpo_04_t2.domain.User;
import org.example.tpo_04_t2.services.ArticleService;
import org.example.tpo_04_t2.services.BlogService;
import org.example.tpo_04_t2.services.RoleService;
import org.example.tpo_04_t2.services.UserService;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Controller
public class MainController {

    private final ArticleService articleService;
    private final BlogService blogService;
    private final UserService userService;
    private final RoleService roleService;

    public MainController(ArticleService articleService,
                          BlogService blogService,
                          UserService userService,
                          RoleService roleService) {
        this.articleService = articleService;
        this.blogService = blogService;
        this.userService = userService;
        this.roleService = roleService;
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;
        while (!exit) {
            printMainMenu();
            int operation = readInt(scanner);
            if (operation == 0) {
                exit = true;
                System.out.println("Exiting application.");
                continue;
            }

            if (operation == 5) {
                searchEntity(scanner);
            } else {
                printEntityMenu();
                int entity = readInt(scanner);
                switch (operation) {
                    case 1: // Show
                        showEntity(entity);
                        break;
                    case 2: // Add
                        addEntity(entity, scanner);
                        break;
                    case 3: // Update
                        updateEntity(entity, scanner);
                        break;
                    case 4: // Delete
                        deleteEntity(entity, scanner);
                        break;
                    default:
                        System.out.println("Invalid operation.");
                }
            }
            System.out.println();
        }
        scanner.close();
    }

    // Reads an integer with error handling
    private int readInt(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number, try again.");
            return readInt(scanner);
        }
    }

    private void printMainMenu() {
        System.out.println("=== Main Menu ===");
        System.out.println("1. Show all");
        System.out.println("2. Add");
        System.out.println("3. Update");
        System.out.println("4. Delete");
        System.out.println("5. Search by parameter");
        System.out.println("0. Exit");
        System.out.print("Enter operation: ");
    }

    private void printEntityMenu() {
        System.out.println("Select entity:");
        System.out.println("1. Article");
        System.out.println("2. Blog");
        System.out.println("3. User");
        System.out.println("4. Role");
        System.out.print("Enter entity number: ");
    }

    // SHOW operations
    private void showEntity(int entity) {
        switch (entity) {
            case 1:
                List<Article> articles = articleService.getAllArticles();
                articles.forEach(System.out::println);
                break;
            case 2:
                List<Blog> blogs = blogService.getAllBlogs();
                blogs.forEach(System.out::println);
                break;
            case 3:
                List<User> users = userService.getAllUsers();
                users.forEach(System.out::println);
                break;
            case 4:
                List<Role> roles = roleService.getAllRoles();
                roles.forEach(System.out::println);
                break;
            default:
                System.out.println("Invalid entity.");
        }
    }

    // ADD operations
    private void addEntity(int entity, Scanner scanner) {
        switch (entity) {
            case 1:
                addArticle(scanner);
                break;
            case 2:
                addBlog(scanner);
                break;
            case 3:
                addUser(scanner);
                break;
            case 4:
                addRole(scanner);
                break;
            default:
                System.out.println("Invalid entity.");
        }
    }

    // UPDATE operations
    private void updateEntity(int entity, Scanner scanner) {
        switch (entity) {
            case 1:
                updateArticle(scanner);
                break;
            case 2:
                updateBlog(scanner);
                break;
            case 3:
                updateUser(scanner);
                break;
            case 4:
                updateRole(scanner);
                break;
            default:
                System.out.println("Invalid entity.");
        }
    }

    // DELETE operations
    private void deleteEntity(int entity, Scanner scanner) {
        switch (entity) {
            case 1:
                deleteArticle(scanner);
                break;
            case 2:
                deleteBlog(scanner);
                break;
            case 3:
                deleteUser(scanner);
                break;
            case 4:
                deleteRole(scanner);
                break;
            default:
                System.out.println("Invalid entity.");
        }
    }

    // SEARCH operations
    private void searchEntity(Scanner scanner) {
        printEntityMenu();
        int entity = readInt(scanner);
        switch (entity) {
            case 1:
                searchArticle(scanner);
                break;
            case 2:
                searchBlog(scanner);
                break;
            case 3:
                searchUser(scanner);
                break;
            case 4:
                searchRole(scanner);
                break;
            default:
                System.out.println("Invalid entity.");
        }
    }

    // ARTICLE CRUD methods
    private void addArticle(Scanner scanner) {
        try {
            Article article = new Article();
            System.out.print("Enter article title: ");
            article.setTitle(scanner.nextLine());
            System.out.print("Enter author id: ");
            Long authorId = Long.parseLong(scanner.nextLine());
            Optional<User> authorOpt = userService.getUserById(authorId);
            if (authorOpt.isPresent()) {
                article.setAuthor(authorOpt.get());
            } else {
                System.out.println("Author not found.");
                return;
            }
            System.out.print("Enter blog id: ");
            Long blogId = Long.parseLong(scanner.nextLine());
            Optional<Blog> blogOpt = blogService.getBlogById(blogId);
            if (blogOpt.isPresent()) {
                article.setBlog(blogOpt.get());
            } else {
                System.out.println("Blog not found.");
                return;
            }
            Article saved = articleService.addArticle(article);
            System.out.println("Article added: " + saved);
        } catch (Exception e) {
            System.out.println("Error adding article: " + e.getMessage());
        }
    }

    private void updateArticle(Scanner scanner) {
        try {
            System.out.print("Enter article id to update: ");
            Long id = Long.parseLong(scanner.nextLine());
            Optional<Article> articleOpt = articleService.getArticleById(id);
            if (articleOpt.isPresent()) {
                Article article = articleOpt.get();
                System.out.print("Enter new article title: ");
                article.setTitle(scanner.nextLine());
                Article updated = articleService.updateArticle(id, article);
                System.out.println("Article updated: " + updated);
            } else {
                System.out.println("Article not found.");
            }
        } catch (Exception e) {
            System.out.println("Error updating article: " + e.getMessage());
        }
    }

    private void deleteArticle(Scanner scanner) {
        try {
            System.out.print("Enter article id to delete: ");
            Long id = Long.parseLong(scanner.nextLine());
            articleService.deleteArticle(id);
            System.out.println("Article deleted.");
        } catch (Exception e) {
            System.out.println("Error deleting article: " + e.getMessage());
        }
    }

    // BLOG CRUD methods
    private void addBlog(Scanner scanner) {
        try {
            Blog blog = new Blog();
            System.out.print("Enter blog name: ");
            blog.setName(scanner.nextLine());
            Blog saved = blogService.addBlog(blog);
            System.out.println("Blog added: " + saved);
        } catch (Exception e) {
            System.out.println("Error adding blog: " + e.getMessage());
        }
    }

    private void updateBlog(Scanner scanner) {
        try {
            System.out.print("Enter blog id to update: ");
            Long id = Long.parseLong(scanner.nextLine());
            Optional<Blog> blogOpt = blogService.getBlogById(id);
            if (blogOpt.isPresent()) {
                Blog blog = blogOpt.get();
                System.out.print("Enter new blog name: ");
                blog.setName(scanner.nextLine());
                Blog updated = blogService.updateBlog(id, blog);
                System.out.println("Blog updated: " + updated);
            } else {
                System.out.println("Blog not found.");
            }
        } catch (Exception e) {
            System.out.println("Error updating blog: " + e.getMessage());
        }
    }

    private void deleteBlog(Scanner scanner) {
        try {
            System.out.print("Enter blog id to delete: ");
            Long id = Long.parseLong(scanner.nextLine());
            blogService.deleteBlog(id);
            System.out.println("Blog deleted.");
        } catch (Exception e) {
            System.out.println("Error deleting blog: " + e.getMessage());
        }
    }

    // USER CRUD methods
    private void addUser(Scanner scanner) {
        try {
            User user = new User();
            System.out.print("Enter user email: ");
            user.setEmail(scanner.nextLine());
            User saved = userService.addUser(user);
            System.out.println("User added: " + saved);
        } catch (Exception e) {
            System.out.println("Error adding user: " + e.getMessage());
        }
    }

    private void updateUser(Scanner scanner) {
        try {
            System.out.print("Enter user id to update: ");
            Long id = Long.parseLong(scanner.nextLine());
            Optional<User> userOpt = userService.getUserById(id);
            if (userOpt.isPresent()) {
                User user = userOpt.get();
                System.out.print("Enter new user email: ");
                user.setEmail(scanner.nextLine());
                User updated = userService.updateUser(id, user);
                System.out.println("User updated: " + updated);
            } else {
                System.out.println("User not found.");
            }
        } catch (Exception e) {
            System.out.println("Error updating user: " + e.getMessage());
        }
    }

    private void deleteUser(Scanner scanner) {
        try {
            System.out.print("Enter user id to delete: ");
            Long id = Long.parseLong(scanner.nextLine());
            userService.deleteUser(id);
            System.out.println("User deleted.");
        } catch (Exception e) {
            System.out.println("Error deleting user: " + e.getMessage());
        }
    }

    // ROLE CRUD methods
    private void addRole(Scanner scanner) {
        try {
            Role role = new Role();
            System.out.print("Enter role name: ");
            role.setName(scanner.nextLine());
            Role saved = roleService.addRole(role);
            System.out.println("Role added: " + saved);
        } catch (Exception e) {
            System.out.println("Error adding role: " + e.getMessage());
        }
    }

    private void updateRole(Scanner scanner) {
        try {
            System.out.print("Enter role id to update: ");
            Long id = Long.parseLong(scanner.nextLine());
            Optional<Role> roleOpt = roleService.getRoleById(id);
            if (roleOpt.isPresent()) {
                Role role = roleOpt.get();
                System.out.print("Enter new role name: ");
                role.setName(scanner.nextLine());
                Role updated = roleService.updateRole(id, role);
                System.out.println("Role updated: " + updated);
            } else {
                System.out.println("Role not found.");
            }
        } catch (Exception e) {
            System.out.println("Error updating role: " + e.getMessage());
        }
    }

    private void deleteRole(Scanner scanner) {
        try {
            System.out.print("Enter role id to delete: ");
            Long id = Long.parseLong(scanner.nextLine());
            roleService.deleteRole(id);
            System.out.println("Role deleted.");
        } catch (Exception e) {
            System.out.println("Error deleting role: " + e.getMessage());
        }
    }

    // SEARCH methods for each entity

    private void searchArticle(Scanner scanner) {
        System.out.println("Search Article by:");
        System.out.println("1. Title");
        System.out.println("2. Author Email");
        int option = readInt(scanner);
        switch (option) {
            case 1:
                System.out.print("Enter article title: ");
                String title = scanner.nextLine();
                Optional<Article> articleOpt = articleService.getArticlesByTitle(title);
                if (articleOpt.isPresent()) {
                    System.out.println("Article found: " + articleOpt.get());
                } else {
                    System.out.println("Article not found.");
                }
                break;
            case 2:
                System.out.print("Enter author email: ");
                String email = scanner.nextLine();
                List<Article> articles = articleService.getArticlesByAuthorEmail(email);
                if (articles.isEmpty()) {
                    System.out.println("No articles found.");
                } else {
                    articles.forEach(System.out::println);
                }
                break;
            default:
                System.out.println("Invalid option.");
        }
    }

    private void searchBlog(Scanner scanner) {
        System.out.println("Search Blog by:");
        System.out.println("1. Name");
        System.out.println("2. Manager Email");
        int option = readInt(scanner);
        switch (option) {
            case 1:
                System.out.print("Enter blog name: ");
                String name = scanner.nextLine();
                Optional<Blog> blogOpt = blogService.getBlogByName(name);
                if (blogOpt.isPresent()) {
                    System.out.println("Blog found: " + blogOpt.get());
                } else {
                    System.out.println("Blog not found.");
                }
                break;
            case 2:
                System.out.print("Enter manager email: ");
                String email = scanner.nextLine();
                List<Blog> blogs = blogService.getAllBlogsByManagerEmail(email);
                if (blogs.isEmpty()) {
                    System.out.println("No blogs found.");
                } else {
                    blogs.forEach(System.out::println);
                }
                break;
            default:
                System.out.println("Invalid option.");
        }
    }

    private void searchUser(Scanner scanner) {
        System.out.println("Search User by:");
        System.out.println("1. Email (single result)");
        System.out.println("2. Email (all matching)");
        int option = readInt(scanner);
        switch (option) {
            case 1:
                System.out.print("Enter user email: ");
                String email = scanner.nextLine();
                Optional<User> userOpt = userService.getUserByEmail(email);
                if (userOpt.isPresent()) {
                    System.out.println("User found: " + userOpt.get());
                } else {
                    System.out.println("User not found.");
                }
                break;
            case 2:
                System.out.print("Enter user email: ");
                String email2 = scanner.nextLine();
                List<User> users = userService.getAllUsersByEmail(email2);
                if (users.isEmpty()) {
                    System.out.println("No users found.");
                } else {
                    users.forEach(System.out::println);
                }
                break;
            default:
                System.out.println("Invalid option.");
        }
    }

    private void searchRole(Scanner scanner) {
        System.out.println("Search Role by:");
        System.out.println("1. Name");
        System.out.println("2. User Email");
        int option = readInt(scanner);
        switch (option) {
            case 1:
                System.out.print("Enter role name: ");
                String name = scanner.nextLine();
                Optional<Role> roleOpt = roleService.getRoleByName(name);
                if (roleOpt.isPresent()) {
                    System.out.println("Role found: " + roleOpt.get());
                } else {
                    System.out.println("Role not found.");
                }
                break;
            case 2:
                System.out.print("Enter user email: ");
                String email = scanner.nextLine();
                List<Role> roles = roleService.getAllRolesByAuthorEmail(email);
                if (roles.isEmpty()) {
                    System.out.println("No roles found.");
                } else {
                    roles.forEach(System.out::println);
                }
                break;
            default:
                System.out.println("Invalid option.");
        }
    }
}