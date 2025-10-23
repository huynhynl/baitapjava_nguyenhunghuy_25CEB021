public class Book {

    public String name;
    public Author author[];
    public double price;
    public int qty=0;

    public Book (String name, Author[] author, double price) {
        this.name = name;
        this.author = author;
        this.price = price;
    }
    public Book (String name, Author[] author, double price, int qty) {
        this.name = name;
        this.author = author;
        this.price = price;
        this.qty = qty;
    }
    public String getName(){
        return name;
    }
    public Author[] getAuthor(){
        return author;
    }
    public double getPrice(){
         return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public String toString(){
        return "Book[name="+name+",author={Author[name="+author[0].name+",email="+author[0].email+",gender="+author[0].gender+"]},price="+price+",qty="+qty+"]";
    }
    public String getAuthorNames(){
        return author[0].name;
    }
 }