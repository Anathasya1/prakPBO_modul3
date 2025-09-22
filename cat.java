
public class cat extends animal {
    
    public cat(String name, int age, String food, Gender gender, Alive alive){
        super(name, age, food, gender, alive);
    }

    @Override
    public String printSound(){
        return "Meow";
    }


    @Override
    public String move(){
        return "Berjalan";
    }

    public String move(int jarak){
        return "The cat name " + name + " Walking for " + jarak + " m";
    }

    @Override
    public String printData(){
        return "Nama: " + name + "\tAge: " + age + "\tFood: " + food + "\tGender: " + gender + "\tAlive: " + alive + "\tSuara: " + printSound(); 
    }
    
}
