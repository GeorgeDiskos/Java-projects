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

public class Constructor {
    
   private  String name;
   private  ArrayList<Cars> producedCars;
   private  int balance;
   
   
    public Constructor(String name, int tbalance) {
        this.name = name;
        this.balance = balance;
        producedCars = new ArrayList<>();
    }


    public String getName() {
        return name;
    }


    public ArrayList<Cars> getProducedCars() {
        return producedCars;  
    }


    public void setName(String name) {
        this.name = name;
    }


    public void setProducedCars(ArrayList<Cars> producedCars) {
        this.producedCars = producedCars;
    }

     public int getBalance() {
        return balance;
    }


    public void setBalance(int balance) {
        this.balance = balance;
    }


    public void addNewCar(Cars c){
        producedCars.add(c); // πρεπει στον listener να παιρνω τα δεδομενα να κανω ενα καινουριο car object και να καλλω την addNewCar
        //πχ κουμπι προσθηκη στο garage
    }

   //στον listener του κουμπιου δημιουργια μοντελου θα φτιαχνω ενα νεο αυτοκινητο και θα το βαζω μεσα στην λιστα με τα μοντελα του κατασκευαστη

    // ο κατασκευαστης πρεπει να μπορει να διαχειριζεατι τον αριθμο των αυτοκινητων καθε μοντελου που εχει
    public void EditAmount(int a, String carFromList){

       for(Cars car: producedCars){
          if(car.getModelName() == carFromList){
              car.setAmount(a);
            }
        }
    }


    
    public void sellCar(Cars c){
        for (Cars car : producedCars){
            if (car.getModelName() == c.getModelName()){
                balance += car.getPrice();
                car.setAmount(car.getAmount() - 1);
                
            }
        }
    }
   
    

}