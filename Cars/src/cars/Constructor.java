/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cars;

import java.util.ArrayList;

/**
 *
 * @author giorg
 */
public class Constructor {

    private String name;
    ArrayList<Cars> productedModels;
    ArrayList<Factory> factories;
    private double balance;

    public Constructor(String name, ArrayList<Cars> productedModels, ArrayList<Factory> factories, double balance) {
        this.name = name;
        productedModels = new ArrayList();
        factories = new ArrayList();
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<Cars> getProductedModels() {
        return productedModels;
    }

    public void setProductedModels(ArrayList<Cars> productedModels) {
        this.productedModels = productedModels;
    }

    public ArrayList<Factory> getFactories() {
        return factories;
    }

    public void setFactories(ArrayList<Factory> factories) {
        this.factories = factories;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
    
    
}
