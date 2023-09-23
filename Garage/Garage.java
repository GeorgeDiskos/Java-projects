import java.util.ArrayList;

public class Garage {
    private ArrayList<Cars> garageCars;

   private  String name;
   private  int balance;
    
    
    public Garage(String name, int balance) {
        this.name = name;
        this.balance = balance;
        garageCars = new ArrayList<>();
    }


    public void buyFromConstructor(String nameFromList){
        //πρεπει να το κανω με το amount
        for(Cars car : garageCars){
            if(car.getModelName == nameFromList){
                car.setAmount(car.getAmount() + 1);
                balance -= c.getPrice();
                car.sellCar(car);
            }
        }

       


    }

    // public void buyFromThird(Cars c){

        
    // }


    
}
