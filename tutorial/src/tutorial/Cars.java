/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tutorial;

/**
 *
 * @author giorg
 */
public class Cars {
    private   String modelName;   
   private int amount;
   private String id;
   private int cubism;
   private int hp;
   private double price;
   private String Color;
   private int rimSize;
   private String typeOfDamage;   //θα επιλεγονται συγκεκριμενες βλαβες απο λιστα στο ui
   
   
   
    public Cars(String modelName, int cubism, int hp, double price, String color, int rimSize, String typeOfDamage, String id, int amount) {
        this.modelName = modelName;
        this.cubism = cubism;
        this.hp = hp;
        this.price = price;
        this.Color = color;
        this.rimSize = rimSize;
        this.typeOfDamage = typeOfDamage;
        this.id = id;
        this.amount = amount;

    }



    public String getModelName() {
        return modelName;
    }



    public int getCubism() {
        return cubism;
    }



    public int getHp() {
        return hp;
    }



    public double getPrice() {
        return price;
    }



    public String getColor() {
        return Color;
    }



    public int getRimSize() {
        return rimSize;
    }



    public String getTypeOfDamage() {
        return typeOfDamage;
    }



    public void setModelName(String modelName) {
        this.modelName = modelName;
    }



    public void setCubism(int cubism) {
        this.cubism = cubism;
    }



    public void setHp(int hp) {
        this.hp = hp;
    }



    public void setPrice(double price) {
        this.price = price;
    }



    public void setColor(String color) {
        Color = color;
    }



    public void setRimSize(int rimSize) {
        this.rimSize = rimSize;
    }



    public void setTypeOfDamage(String typeOfDamage) {
        this.typeOfDamage = typeOfDamage;
    }



    public String getId() {
        return id;
    }



    public void setId(String id) {
        this.id = id;
    }



    public int getAmount() {
        return amount;
    }



    public void setAmount(int amount) {
        this.amount = amount;
    }

    


    

    


    
    



    
}

