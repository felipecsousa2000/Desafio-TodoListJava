package br.com.felipe.desafio_todolist.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.felipe.desafio_todolist.entity.Todo;

public interface TodoRepository  extends JpaRepository <Todo, Long>{
    
}
