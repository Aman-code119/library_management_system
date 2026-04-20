public class student_book {
        private String sname;
        private String semail;
        private String srolno;
        private String bname;
        private String btitle;
        private String bauthor;
        private String bisbn;
        private int bqnty;;
        public student_book(String sname, String email, String rol, String name, String title, String author, String isbn, int qt)
        {
            this.sname=sname;
            this.semail=email;
            this.srolno=rol;
            this.bname=name;
            this.btitle=title;
            this.bauthor=author;
            this.bisbn=isbn;
            this.bqnty=qt;
        }
        public String getSname() { return sname; }
        public String getSemail() { return semail; }
        public String getSrolno() { return srolno; }
        public String getName() { return bname; }
        public String getTitle() { return btitle; }
        public String getAuthor() { return bauthor; }
        public String getIsbn() { return bisbn; }
        public int getQuantity() { return bqnty; }
}