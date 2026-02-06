//Java Program to illustrate the use of the Book class, which
//has title, price, and discount.
class Book
{
    String title;
    double price;
    double discount;

    void insert(String t, double p, double d) {
        title = t;
        price = p;
        discount = d;

    }
    void calculateFinalPrice()
    {System.out.println("Final price of " + title + ": $" + (price - (price * discount / 100)));}
}
class TestBook2
{
      void main(String args[]){
        Book b1=new Book(), b2=new Book(), b3=new Book(); //creating two objects
        b1.insert("Java Programming", 65,10);
        b2.insert("Discrete Mathematics",55,8);
        b3.insert("Wuthering Waves", 85, 8);
        b1.calculateFinalPrice();
        b2.calculateFinalPrice ();
        b3.calculateFinalPrice();
    }
}

/*

What are the advantages of creating multiple objects of one type only, as we do in the case of primitives?

The advantage is that we use the amount of resource of memory in our system for multiple objects that might vary
in only on certain values, and it's not necessary to create a new class for each instance of object. Only one constructor
can create and it is completely fine because it will always use the amount. Also it helps to mantain the code and the proper encapsulation of it.
Being able to sustain it to large time.
 */