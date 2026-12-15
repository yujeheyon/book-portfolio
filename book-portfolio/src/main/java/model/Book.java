package model;
import java.time.LocalDateTime;

public class Book 
{
    private int bookId;             // 도서번호
    private String title;           // 제목
    private String author;          // 저자
    private String publisher;       // 출판사
    private int price;              // 가격
    private String description;     // 설명
    private String originFilename;  // 원본 파일명
    private String savedFilename;   // 저장 파일명
    private LocalDateTime createAt; // 날짜 

    public Book() {}

    public Book(int bookId, String title, String author, String publisher, int price, String desciption, String originFilename, String savedFilename, LocalDateTime createAt)
    {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.price = price;
        this.description = desciption;
        this.originFilename = originFilename;
        this.savedFilename = savedFilename;
        this.createAt = createAt;
    }

    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getPublisher() { return publisher; }
    public void setPublisher(String publisher) { this.publisher = publisher; }

    public int getPrice() { return price; }
    public void setPrice(int price) { this.price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getOriginFilename() { return originFilename; }
    public void setOriginFilename(String originFilename) { this.originFilename = originFilename; }

    public String getSavedFilename() { return savedFilename; }
    public void setSavedFilename(String savedFilename) { this.savedFilename = savedFilename; }

    public LocalDateTime getCreateAt() { return createAt; }
    public void setCreateAt(LocalDateTime createAt) { this.createAt = createAt; }
}
