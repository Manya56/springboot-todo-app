package com.app.todoapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.todoapp.models.Task;

public interface TaskRepo extends JpaRepository<Task,Long>{

	List<Task> findAll();

}
