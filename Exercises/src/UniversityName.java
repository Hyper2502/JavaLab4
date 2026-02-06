class UniversityName
{
    String universityName;
    // constructor accepting a single value
    UniversityName(String name) {
        universityName = name;
        System.out.println("University: " + universityName);
    }

     static void main(String[] args) {

        // call the constructor by passing a single value
        UniversityName obj1 = new UniversityName("Keiser");
        UniversityName obj2 = new UniversityName("Harvard");
        UniversityName obj3 = new UniversityName("Columbia");
    }
}
/*
The Output is:
University: Keiser
University: Harvard
University: Columbia



 */