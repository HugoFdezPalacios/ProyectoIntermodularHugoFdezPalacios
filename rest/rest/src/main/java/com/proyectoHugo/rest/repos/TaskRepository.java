package com.proyectoHugo.rest.repos;
import com.proyectoHugo.rest.model.Task;
import com.proyectoHugo.rest.users.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByAuthor(User author);

}