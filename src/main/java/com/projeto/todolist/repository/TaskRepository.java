package com.projeto.todolist.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projeto.todolist.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
}