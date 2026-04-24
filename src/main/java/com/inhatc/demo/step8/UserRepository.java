package com.inhatc.demo.step8;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<SiteUser, Long> {
  Optional<SiteUser> findByUsername(String username);
}
