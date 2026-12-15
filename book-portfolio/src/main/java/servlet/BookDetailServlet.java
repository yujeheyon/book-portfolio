package servlet;

import java.io.IOException;
import java.time.format.DateTimeFormatter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Book;
import model.BookRepository;

@WebServlet("/books/detail")
public class BookDetailServlet extends HttpServlet
{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        if(request.getServletPath().equals("/books/detail"))
        {
            Book book = null;
            try
            {
                book = BookRepository.findById(Integer.parseInt(request.getParameter("id")));
            }catch(NumberFormatException e)
            {
                request.setAttribute("book", null);
                request.getRequestDispatcher("/WEB-INF/views/bookDetail.jsp").forward(request, response);
                return;    
            }

            if(book != null)
            {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                String createAt = book.getCreateAt().format(formatter);
                request.setAttribute("createAt", createAt);
            }

            request.setAttribute("book", book);
            request.getRequestDispatcher("/WEB-INF/views/bookDetail.jsp").forward(request, response);
            return;
        }
    }
}
