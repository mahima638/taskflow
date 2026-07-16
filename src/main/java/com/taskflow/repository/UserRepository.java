package com.taskflow.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.taskflow.entity.Task;
import com.taskflow.entity.User;

public interface UserRepository  extends JpaRepository<User,Long> { 

}
