/**
 * 
 */

function getDetails() {
	jQuery.ajax({
		url: "http://localhost:8080/book_service/rest/books/" + $("#id").val(),
		type: "GET",
		contentType: "application/json",
		dataType: "json",
		success: function(data, textStatus, errorThrown) {
			$("#title").text(data.title);
			$("#price").text(data.price);
		},
		error: function(jqXHR, textStatus, errorThrown) {
			$("#title").text("Sorry! Book not found!");
			$("#price").text("");
		},
		timeout: 120000
	});
}

// load all books
function loadBooks() {
	jQuery.ajax({
		url: "http://localhost:8080/book_service/rest/books",
		type: "GET",
		contentType: "application/json",
		dataType: "json",
		success: function(data, textStatus, errorThrown) {
			$("#bookList").empty();

			$.each(data, function(index, book) {
				$("#bookList").append(
					"<li>ID: " + book.id + ", Title: " + book.title + ", Price: " + book.price + "</li>"
				);
			});

			$("#message").text("");
		},
		error: function(jqXHR, textStatus, errorThrown) {
			$("#message").text("Error loading books");
		},
		timeout: 120000
	});
}

// remove book
function deleteBook() {
	jQuery.ajax({
		url: "http://localhost:8080/book_service/rest/books/" + $("#deleteId").val(),
		type: "DELETE",
		contentType: "application/json",
		success: function(data, textStatus, errorThrown) {
			$("#message").text(data);
			loadBooks();
		},
		error: function(jqXHR, textStatus, errorThrown) {
			$("#message").text("Error deleting book");
		},
		timeout: 120000
	});
}

// add book
function addBook() {
	var bookObj = {
		id: parseInt($("#bookId").val()),
		title: $("#bookTitle").val(),
		price: parseFloat($("#bookPrice").val())
	};

	jQuery.ajax({
		url: "http://localhost:8080/book_service/rest/books",
		type: "POST",
		contentType: "application/json",
		data: JSON.stringify(bookObj),
		success: function(data, textStatus, errorThrown) {
			$("#message").text(data);
			loadBooks();
		},
		error: function(jqXHR, textStatus, errorThrown) {
			$("#message").text("Error adding book");
		},
		timeout: 120000
	});
}