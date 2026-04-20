public class book_info
{
   private String bname;
   private String btitle;
   private String bauthor;
   private String bisbn;
   private int bqnty;;
   public book_info(String name, String title, String author, String isbn, int qt)
    {
        this.bname=name;
        this.btitle=title;
        this.bauthor=author;
        this.bisbn=isbn;
        this.bqnty=qt;
    }
    public String getName() { return bname; }
    public String getTitle() { return btitle; }
    public String getAuthor() { return bauthor; }
    public String getIsbn() { return bisbn; }
    public int getQuantity() { return bqnty; }
}