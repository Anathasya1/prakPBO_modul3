public class dog extends animal {
    
    public dog(String name, int age, String food, Gender gender, Alive alive){
        super(name, age, food, gender, alive);
    }

    @Override
    public String printSound(){
        return "Guk guk";
    }

    @Override
    public String move(){
        return "Berjalan";
    }

    public String move(int jarak){
        return "The dog name " + name + " Walking for " + jarak + " m";
    }

    @Override
    public String printData(){
        return "Nama: " + name + "\tAge: " + age + "\tFood: " + food + "\tGender: " + gender + "\tAlive: " + alive + "\tSuara: " + printSound(); 
    }
}
 

