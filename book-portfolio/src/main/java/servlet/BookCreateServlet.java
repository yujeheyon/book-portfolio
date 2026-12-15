package servlet;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import model.Book;
import model.BookRepository;

@WebServlet("/books/new")
@MultipartConfig(fileSizeThreshold = 1024 * 1024, maxFileSize = 2 * 1024 * 1024, maxRequestSize = 5 * 1024 * 1024)
public class BookCreateServlet extends HttpServlet
{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        request.getRequestDispatcher("/WEB-INF/views/bookForm.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        request.setCharacterEncoding("UTF-8");
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String publisher = request.getParameter("publisher");
        String priceValue = request.getParameter("price");
        String description = request.getParameter("description");
        Part part = request.getPart("image");
        String originFileName = null;
        String savedFileName = null;

        title = title == null ? "" : title.trim();
        author = author == null ? "" : author.trim();
        publisher = publisher == null ? "" : publisher.trim();
        priceValue = priceValue == null ? "" : priceValue.trim();
        description = description == null ? "" : description.trim();

        request.setAttribute("title", title);
        request.setAttribute("author", author);
        request.setAttribute("publisher", publisher);
        request.setAttribute("priceValue", priceValue);
        request.setAttribute("description", description);
        
        // publisher와 description은 not null이 아니기 때문에 검사 제외
        if(title.isBlank())
        {
            request.setAttribute("errMsg", "제목을 입력하세요.");
            request.getRequestDispatcher("/WEB-INF/views/bookForm.jsp").forward(request, response);
            return;
        }

        if(author.isBlank())
        {
            request.setAttribute("errMsg", "저자를 입력하세요.");
            request.getRequestDispatcher("/WEB-INF/views/bookForm.jsp").forward(request, response);
            return;
        }

        int price = 0;

        // priceValue가 비어있지 않을 때
        if(!priceValue.isBlank())
        {
            try
            {
                price = Integer.parseInt(priceValue);

                if(price < 0)
                {
                    request.setAttribute("errMsg", "가격은 0원 이상이어야 합니다.");
                    request.getRequestDispatcher("/WEB-INF/views/bookForm.jsp").forward(request, response);
                    return;
                }
            }catch(NumberFormatException e)
            {
                request.setAttribute("errMsg", "가격은 정수만 입력할 수 있습니다.");
                request.getRequestDispatcher("/WEB-INF/views/bookForm.jsp").forward(request, response);
                return;
            }
        // 비어있을 때
        }else
        {
            request.setAttribute("errMsg", "가격을 입력하세요.");
            request.getRequestDispatcher("/WEB-INF/views/bookForm.jsp").forward(request, response);
            return;
        }

        // 이미지
        if(part != null && part.getSize() > 0)
        {
            originFileName = Path.of(part.getSubmittedFileName()).getFileName().toString();

            String ext = imageExtension(part);

            if(ext == null)
            {
                request.setAttribute("errMsg", "PNG 또는 JPG 파일만 올릴 수 있습니다.");
                request.getRequestDispatcher("/WEB-INF/views/bookForm.jsp").forward(request, response);
                return;
            }

            savedFileName = UUID.randomUUID() + ext;

            // 이미지 저장 경로
            Path uploadDir = Path.of("C:/uploads/books");

            Files.createDirectories(uploadDir);

            // 이미지 저장
            try(InputStream in = part.getInputStream())
            {
                Files.copy(in, uploadDir.resolve(savedFileName));
            }
        }

        // Book 객체 생성
        Book book = new Book(
            0, title, author, publisher, price, description, originFileName, savedFileName, null
        );

        // int 타입으로 받음으로써 등록 결과를 판단할 수 있음
        int result = BookRepository.insert(book);

        if(result > 0)
        {
            // 새로고침으로 인한 중복 등록 방지
            response.sendRedirect(request.getContextPath() + "/books");
            return;
        }

        request.setAttribute("errMsg", "도서 등록에 실패했습니다.");
        request.getRequestDispatcher("/WEB-INF/views/bookForm.jsp").forward(request, response);
        return;
    }

    private String imageExtension(Part part) throws IOException 
    {
        byte[] head = new byte[8];
        int n;
        try (InputStream in = part.getInputStream()) 
        {
            n = in.readNBytes(head, 0, 8);
        }
        if (n >= 8 && head[0] == (byte) 0x89 && head[1] == 'P' && head[2] == 'N' && head[3] == 'G') 
        {
            return ".png";
        }
        if (n >= 3 && head[0] == (byte) 0xFF && head[1] == (byte) 0xD8 && head[2] == (byte) 0xFF) 
        {
            return ".jpg";
        }
        return null;
    }
}
