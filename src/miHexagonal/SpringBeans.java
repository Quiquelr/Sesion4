package miHexagonal;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import miHexagonal.core.driven_ports.BookRepository;
import miHexagonal.core.driver_ports.copy.BookService;
import miHexagonal.core.driver_ports.copy.BookServiceImpl;

@Configuration
public class SpringBeans {
	@Bean
	BookService bookService(final BookRepository bookRepository) {
		return new BookServiceImpl(bookRepository);
	}
}
