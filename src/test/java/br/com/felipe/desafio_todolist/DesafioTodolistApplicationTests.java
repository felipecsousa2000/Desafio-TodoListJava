package br.com.felipe.desafio_todolist;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;

import br.com.felipe.desafio_todolist.entity.Todo;

@SpringBootTest
class DesafioTodolistApplicationTests {
	@Autowired
	private WebTestClient webTestClient;
	
	@Test
	void testCreateTodoSuccess() {
		var todo = new Todo("todo1", "desc todo 1",false, 1);


	}

	@Test
	void testCreateTodoFailure() {
	}

}
