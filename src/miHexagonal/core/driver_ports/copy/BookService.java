package miHexagonal.core.driver_ports.copy;

import miHexagonal.core.domain.Book;

public interface BookService {
	Book getBook(Long id);
}
