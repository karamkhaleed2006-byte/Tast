package Book;
public class Book {


 private String title;
 private int pages;
 private boolean isBorrowed;

 private static final int DEFAULT_PAGES = 50;

 public Book() {
 }

 public Book(String title) {
  this(title, DEFAULT_PAGES);
 }

 public Book(String title, int pages) {
  this.title = (title == null || title.trim().isEmpty()) ? "Untitled" : title;
  this.pages = (pages > 0) ? pages : DEFAULT_PAGES;
  this.isBorrowed = false;
 }

 public Book(String title, int pages, boolean isBorrowed) {
  this(title, pages);
  this.isBorrowed = isBorrowed;
 }


 public String getTitle() {
  return title;
 }

 public int getPages() {
  return pages;
 }

 public boolean isBorrowed() {
  return isBorrowed;
 }


 public void setTitle(String title) {
  if (title != null && !title.trim().isEmpty()) {
   this.title = title;
  }
 }

 public boolean setPages(int pages) {
  if (pages > 0) {
   this.pages = pages;
   return true;
  }
  return false;
 }


 public boolean borrowBook() {
  if (isBorrowed) {
   return false;
  }
  isBorrowed = true;
  return true;
 }

 public boolean borrowBook(int days) {
  if (isBorrowed || days <= 0) {
   return false;
  }
  isBorrowed = true;
  return true;
 }


 public boolean returnBook() {
  if (!isBorrowed) {
   return false;
  }
  isBorrowed = false;
  return true;
 }


 public void printInfo() {
  System.out.println("Book: " + title + " | Pages: " + pages + " | Borrowed: " + isBorrowed);
 }
}