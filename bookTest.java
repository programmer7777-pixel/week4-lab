class LibraryBook{
    private String bookTitle;
    private int pages;

    public LibraryBook(){
        bookTitle="Unknown";
        pages=1;
    }

    public LibraryBook(String title, int p){
        bookTitle=title;
        if(p<0){
            pages=0;
        }else{
            pages=p;
        }
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
        if(pages<0){
            System.out.print("The pages should be updated:");
            getPages();
        }
    }

    public boolean isThick(){
        if(pages>500){
            return true;
        }else{
            return false;
        }
    }
}

public class bookTest {
    public static void main(String[] args){

        LibraryBook book1=new LibraryBook("calculus", 600);
        LibraryBook book2=new LibraryBook("physics", -10);

        System.out.println("book1 title: "+book1.getBookTitle());
        System.out.println("book1 pages: "+book1.getPages());
        if(book1.isThick()){
            System.out.println("it is thick");
        }else{
            System.out.println("it is not thick");
        }


        System.out.println("book2 title: "+book2.getBookTitle());
        System.out.println("book2 pages: "+book2.getPages());
        if(book1.isThick()){
            System.out.println("it is thick");
        }else{
            System.out.println("it is not thick");
        }
    }

}
