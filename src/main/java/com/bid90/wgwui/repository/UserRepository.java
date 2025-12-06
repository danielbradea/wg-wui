package com.bid90.wgwui.repository;

import com.bid90.wgwui.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
