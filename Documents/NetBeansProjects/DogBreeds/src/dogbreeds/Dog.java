/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dogbreeds;

import java.io.Serializable;

/**
 *
 * @author tonyn
 */

// Parent class for all dog types
// Serializable allows objects to be saved/loaded from file
public class Dog implements Serializable {
    
    private String dogBreed;
    private int age;
    private double weight;
    private String size; // small, medium, large
    private String temperament;
    
    
    
    public Dog(String dogBreed, int age, double weight, String size, String temperament) {
        this.dogBreed = dogBreed;
        this.age = age;
        this.weight = weight;
        this.size = size;
        this.temperament = temperament;
    }
    // Getters - allow other classes to read private fields

    public String getDogBreed() {
        return dogBreed;
    }
    
    public int getAge() {
        return age;
    }

    public double getWeight() {
        return weight;
    }
    

    public String getSize() {
        return size;
    }

    public String getTemperament() {
        return temperament;
    }
    
    
    // Setters - allow other classes to update private fields
    public void setDogBreed(String dogBreed) {
        this.dogBreed = dogBreed;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
     
    public void setWeight(double weight) {
        this.weight = weight;
    }
    
    public void setSize(String size) {
        this.size = size;
    }
    
    public void setTemperament(String temperament) {
        this.temperament = temperament;
    }
    // toString formats the object as a readable string to display in the GUI
    @Override
    public String toString() {
       return "Dog{" + "breedName= " + dogBreed + ", age= " + age + ", weight=  " + weight + ", size= " + size + ", temperament= " + temperament +'}'; 
    }
    
    
}
