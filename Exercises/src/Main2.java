/*
Explain the difference between a Parameterized Constructor and no-arg constructor
A Key difference is that a no-arg constructor doesn't take any parameters and it is able to initializes the program without
any kind of difficulty meanwhile the parameterized one can take any kind defined value given by the user and intiliazes.

The compiler would need to clarify if it is a no-arg construtor to being able to pass information through the program.

 */

class Main2
{
    int grade;

    Main2(int grade){
        this.grade= grade;
        System.out.println("this reference = " + this);
    }

    public static void main(String[] args) {
        Main2 obj = new Main2(89);
        System.out.println("object reference = " + obj);
    }
}