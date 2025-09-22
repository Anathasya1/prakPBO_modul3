public class duck extends animal {
    public duck(String name, int age, String food, Gender gender, Alive alive){
        super(name, age, food, gender, alive);
    }

    @Override
    public String printSound(){
        return "kwekk kweek";
    }

    @Override
    public String move(){
        return "Jalan";
    }

    public String move(int jarak){
        return "The duck name " + name + " Swims for " + jarak + " m";
    }

    @Override
    public String printData(){
        return "Nama: " + name + "\tAge: " + age + "\tFood: " + food + "\tGender: " + gender + "\tAlive: " + alive + "\tSuara: " + printSound(); 
    }
}
