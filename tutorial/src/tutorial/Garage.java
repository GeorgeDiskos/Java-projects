/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tutorial;

/**
 *
 * @author giorg
 */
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


    public Cars buyFromConstructor(String nameFromList){
       
        for(Cars car : garageCars){
            if(car.getModelName() == nameFromList){
                car.setAmount(car.getAmount() + 1);
                balance -= car.getPrice();
                return car;
                
               // sellCar(car);
               //στον listener να δω αν γινεται να καλέσω την sellCar
            }
        }

       


    }

    // public void buyFromThird(Cars c){

        
    // }


    
}
