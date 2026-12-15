package model;
import java.sql.Timestamp;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BookRepository 
{
    private BookRepository() {}

    // 도서 목록 리스트 보여주기
    public static List<Book> findAll()
    {
        List<Book> books = new ArrayList<>();
        
        DBConnection db = new DBConnection();
        db.openDB();

        Connection conn = db.getConn();

        if(conn == null) { return books; }

        String sql = "SELECT * FROM BOOK ORDER BY BOOK_ID DESC";
        
        try(
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
        ){
            while(rs.next())
            {
                Timestamp timestamp = rs.getTimestamp("CREATED_AT");
                LocalDateTime createAt = null;
                if(timestamp != null)
                {
                    createAt = timestamp.toLocalDateTime();
                }

                Book book = new Book(
                    rs.getInt("BOOK_ID"),
                    rs.getString("TITLE"),
                    rs.getString("AUTHOR"),
                    rs.getString("PUBLISHER"),
                    rs.getInt("PRICE"),
                    rs.getString("DESCRIPTION"),
                    rs.getString("ORGIN_FILENAME"),
                    rs.getString("SAVED_FILENAME"),
                    createAt
                );

                books.add(book);
            }
        }catch(SQLException e)
        {
            e.printStackTrace();
        }finally
        {
            db.closeDB();
        }

        return books;
    }

    // 도서번호를 꺼내서 상세보기
    public static Book findById(int id)
    {
        Book book = null;

        DBConnection db = new DBConnection();
        db.openDB();

        Connection conn = db.getConn();

        if(conn == null) { return null; }

        String sql = "SELECT * FROM BOOK WHERE BOOK_ID = ?";

        try(
            PreparedStatement pstmt = conn.prepareStatement(sql);
        ){
            pstmt.setInt(1, id);
            try(
                ResultSet rs = pstmt.executeQuery()
            ){
                if(rs.next())
                {
                    Timestamp timestamp = rs.getTimestamp("CREATED_AT");

                    LocalDateTime createdAt = null;

                    if(timestamp != null)
                    {
                        createdAt = timestamp.toLocalDateTime();
                    }

                    book = new Book(
                        rs.getInt("BOOK_ID"),
                        rs.getString("TITLE"),
                        rs.getString("AUTHOR"),
                        rs.getString("PUBLISHER"),
                        rs.getInt("PRICE"),
                        rs.getString("DESCRIPTION"),
                        rs.getString("ORGIN_FILENAME"),
                        rs.getString("SAVED_FILENAME"),
                        createdAt
                    );
                }
            }
        }catch(SQLException e)
        {
            e.printStackTrace();
        }finally
        {
            db.closeDB();
        }
        return book;
    }

    // DB에 추가 도서 등록하기
    // SQL 실행 결과로 몇 개의 행이 변경되었는지 확인하기 위함
    public static int insert(Book book)
    {
        DBConnection db = new DBConnection();
        
        String sql = """
            INSERT INTO BOOK(
                TITLE,
                AUTHOR,
                PUBLISHER,
                PRICE,
                DESCRIPTION,
                ORGIN_FILENAME,
                SAVED_FILENAME
            )
            VALUES(?, ?, ?, ?, ?, ?, ?)
        """;
            
        db.openDB();
            
        try
        {
            Connection conn = db.getConn();
            try(
                PreparedStatement pstmt = conn.prepareStatement(sql)
            ){
                pstmt.setString(1, book.getTitle());
                pstmt.setString(2, book.getAuthor());
                pstmt.setString(3, book.getPublisher());
                pstmt.setInt(4, book.getPrice());
                pstmt.setString(5, book.getDescription());
                pstmt.setString(6, book.getOriginFilename());
                pstmt.setString(7, book.getSavedFilename());

                return pstmt.executeUpdate();
            }
        }catch(SQLException e)
        {
            e.printStackTrace();
            return 0;
        }finally
        {
            db.closeDB();
        }
    }
}
