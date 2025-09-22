abstract class animal{
    String name;
    int age;
    String food;
    Gender gender;
    Alive alive;

    public animal(String name, int age, String food, Gender gender, Alive alive){
        this.name = name;
        this.age = age;
        this.food = food;
        this.gender = gender;
        this.alive = alive;
    }

    
    public String printSound(){
        return "?";
    }
    
    public boolean isAlive(){
        if (this.alive == Alive.ALIVE) {
            return true;
        } else {
            return false;
        }
    }
    
    public String move(){
        return "?";
    }

    public String printData(){
        String print = "Nama: " + name + "\tAge: " + age + "\tFood: " + food + "\tGender: " + gender + "\tAlive: " + alive + "\tSuara: " + printSound();
        return print;
    }

    public static void main(String[] args) {
        cat kucing = new cat("cica", 3, "whiskas", Gender.FEMALE, Alive.ALIVE);
        dog anjing = new dog("siee", 10, "dog food", Gender.MALE, Alive.DEAD);
        duck bebek = new duck("yaya", 2, "ikan", Gender.MALE, Alive.ALIVE);
        horse kuda= new horse("fola", 8, "rumput", Gender.FEMALE, Alive.DEAD);

        System.out.println(kucing.printData());
        System.out.println(anjing.printData());
        System.out.println(bebek.printData());
        System.out.println(kuda.printData());

    }

}

// public void App(){
//     Gender gender = Gender.FEMALE;
//     Alive alive = Alive.ALIVE;

//     cat kucing = new cat("cica", 1, "wiskas", gender, alive);
// }


