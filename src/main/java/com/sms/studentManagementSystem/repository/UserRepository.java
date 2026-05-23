package com.sms.studentManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.sms.studentManagementSystem.model.Users;

@Repository
public interface UserRepository extends JpaRepository<Users, Long>{
	
	@Query("SELECT COUNT(u) > 0 FROM User u WHERE u.username = :username")
	boolean existsByUsername(@Param("username") String username);
	
}
