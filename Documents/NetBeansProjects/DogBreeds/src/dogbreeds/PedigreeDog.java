/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dogbreeds;

/**
 *
 * @author tonyn
 */

// Subclass of Dog - inherits all Dog fields and methods through inheritance
public class PedigreeDog extends Dog {
    public String registrationNumber; // extra field specific to pedigree dogs only
    
    // Parameterised constructor, super() passes shared fields up to parent Dog class
    public PedigreeDog(String breedName, int age, double weight, 
            String size, String temperament, String registrationNumber) {
        super(breedName, age, weight, size, temperament);
        this.registrationNumber = registrationNumber;
    }  

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }
}
