/**
 * 
 */


function getDetails(){
	
	jQuery.ajax({
        url: "http://localhost:8080/Book_Service_lab5/rest/books/" + $("#id").val(),
        type: "GET",
        contentType: "application/json",  
        dataType:'json',
        success: function(data, textStatus, errorThrown) {
            //here is your json.
              // process it
        	  $("#title").text(data.title);
        	  $("#price").text(data.price);

        },
        error : function(jqXHR, textStatus, errorThrown) {
        		$("#title").text("Sorry! Book not found!");
        		$("#price").text("");
        },
        timeout: 120000,
    });
};




// todo (optional): javascript fn to remove book
function deleteBook() {
    var id = $("#deleteId").val();
    jQuery.ajax({
        url: "http://localhost:8080/Book_Service_lab5/rest/books/" + id,
        type: "DELETE",
        success: function() {
            $("#deleteResult").text("Book deleted successfully.");
        },
        error: function() {
            $("#deleteResult").text("Book not found.");
        },
        timeout: 120000,
    });
}

// todo (optional): javascript function to add book
function addBook() {
    var book = {
        id: parseInt($("#newId").val()),
        title: $("#newTitle").val(),
        price: parseInt($("#newPrice").val())
    };
    jQuery.ajax({
        url: "http://localhost:8080/Book_Service_lab5/rest/books",
        type: "POST",
        contentType: "application/json",
        dataType: 'json',
        data: JSON.stringify(book),
        success: function(data) {
            $("#addResult").text("Book added: " + data.title + " (ID: " + data.id + ")");
        },
        error: function() {
            $("#addResult").text("Failed to add book.");
        },
        timeout: 120000,
    });
}
