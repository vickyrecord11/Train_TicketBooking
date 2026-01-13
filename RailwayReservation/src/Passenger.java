class Passenger {
    static int idCounter = 1;

    int id;
    String name;
    int age;
    String gender;
    String berth;

    Passenger(String name, int age, String gender, String berth) {
        this.id = idCounter++;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.berth = berth;
    }
}
