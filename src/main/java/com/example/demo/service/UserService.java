package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

  private final UserRepository repo;

  public UserService(UserRepository repo) {
    this.repo = repo;
  }

  public List<User> getAll() {
    return repo.findAll();
  }

  public User getById(Integer id) {
    return repo.findById(id).orElse(null);
  }

  public User create(User user) {
    return repo.save(user);
  }

  public User update(Integer id, User user) {
    User existing = repo.findById(id).orElse(null);
    if (existing != null) {
      existing.setNombre(user.getNombre());
      existing.setEmail(user.getEmail());
      existing.setRol(user.getRol());
      return repo.save(existing);
    }
    return null;
  }

  public void delete(Integer id) {
    repo.deleteById(id);
  }
}