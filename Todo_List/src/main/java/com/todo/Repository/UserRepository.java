package com.todo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.todo.Entity.userEntity;

@Repository
public interface UserRepository extends JpaRepository<userEntity, String>{
	userEntity findByEmail(String email);
}
