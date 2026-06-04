package bookService;

import java.util.List;

import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.NotFoundException;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/books")
public class BookService {

	List<Book> books;
	
	public BookService() {
		books = Books.getBooks();
	}
	
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public List<Book> getBooks() {
		return books;
	}
	
	@Path("{id}")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Book getBook(@PathParam("id") int id) {
		  for(Book b : books) {
			  if ( b.getId() == id)
				   return b;
		  }
		  // book with the given id is not found, so throw 404 error
		  throw new NotFoundException(); 
	}
	
	// TODO : add book
	@POST
	@Consumes (MediaType.APPLICATION_JSON)
	@Produces (MediaType. APPLICATION_JSON)
	public Response addBook (Book book) {
		Books.addBook (book);
		return Response.status(Response.Status.CREATED).entity(book).header("Access-Control-Allow-Origin", "*").build();

	}

	
	// TODO : delete book
	@Path("{id}")
	@DELETE
	@Produces(MediaType.APPLICATION_JSON)
	public Response deleteBook(@PathParam("id") int id) {
		boolean removed = Books.removeBook(id);
		if(removed) {
			return Response.ok().header("Access-Control-Allow-Origin", "*").build();
		} else {
			throw new NotFoundException();
		}
	}
	
	
		
}
