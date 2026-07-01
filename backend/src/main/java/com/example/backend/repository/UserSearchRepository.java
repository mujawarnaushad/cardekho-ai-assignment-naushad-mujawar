package com.example.backend.repository;

import com.example.backend.entity.UserSearch;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserSearchRepository extends JpaRepository<UserSearch, Long> {
}
