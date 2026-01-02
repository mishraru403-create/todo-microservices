package com.rohan.services;

import com.rohan.repositories.TodoRepository;
import com.rohan.entities.ToDo;
import com.rohan.events.TodoCreatedEvent;
import com.rohan.exceptions.DataNotFoundException;
import com.rohan.infra.EventPublisher;
import com.rohan.monitoring.CallMonitoringAspect;
import com.rohan.monitoring.Monitored;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TodoServiceImpl implements TodoService {

    @Autowired
    private TodoRepository todoRepository;

    @Autowired
    private EventPublisher publisher;

    @Override
    @Monitored
    public Optional<ToDo> findById(long id) {
        return this.todoRepository.findById(id);
    }

    @Override
    @Monitored
    public Boolean delete(long id) throws DataNotFoundException {
        this.findById(id)
                .orElseThrow(() -> new DataNotFoundException("Not found ToDo id " + id));

        this.todoRepository.deleteById(id);
        return true;
    }

    @Override
    @Monitored
    public List<ToDo> all() {
        return this.todoRepository.findAll();
    }

    @Override
    @Monitored
    public ToDo save(ToDo todo) {
        ToDo savedTodo = this.todoRepository.save(todo);
        this.publisher.stream(new TodoCreatedEvent(savedTodo));
        return savedTodo;

    }

    @Override
    @Monitored
    public ToDo updateStatus(long id, ToDo.TodoStatus status) throws DataNotFoundException {
        return this.findById(id)
                .map((t) -> {
                    t.setStatus(status);
                    return todoRepository.save(t);
                }).orElseThrow(() -> new DataNotFoundException("Not found ToDo id " + id));
    }

    @Override
    @Monitored
    public ToDo update(Long id, ToDo toDo) throws DataNotFoundException {
        return this.findById(id)
                .map(todo -> {
                    todo.setCaption(toDo.getCaption());
                    todo.setDescription(toDo.getDescription());
                    todo.setPriority(toDo.getPriority());
                    return save(todo);
                }).orElseThrow(() -> new DataNotFoundException("User not found"));
    }

    @Override
    @Monitored
    public List<ToDo> getByUserEmail(String email) {
        return this.todoRepository.findByUserEmail(email);
    }

}
