import java.util.ArrayList;

public class Garage {
    ArrayList<Cars> garageCars;

    String name;
    int balance;
    
    
    public Garage(String name, int balance) {
        this.name = name;
        this.balance = balance;
        garageCars = new ArrayList<>();
    }


    public void buyFromConstructor(Cars c){
        //πρεπει να το κανω με το amount
        for(Cars car : garageCars){
            if(car.getModelName == )
        }

        balance -= c.getPrice();


    }

    public void buyFromThird(Cars c){

    }


    
}
