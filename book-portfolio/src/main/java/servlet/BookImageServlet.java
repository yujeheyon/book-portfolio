package servlet;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/books/image")
public class BookImageServlet extends HttpServlet
{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        String filename = request.getParameter("filename");

        if(filename == null || filename.isBlank())
        {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        String safeFileName = Path.of(filename).getFileName().toString();

        if(!safeFileName.equals(filename))
        {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        Path imagPath = Path.of("C:/uploads/books", safeFileName);

        if(!Files.exists(imagPath))
        {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        response.setContentType(Files.probeContentType(imagPath));
        Files.copy(imagPath, response.getOutputStream());
    }
}
