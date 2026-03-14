/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dogbreeds;

/**
 *
 * @author tonyn
 */
public class RescueDog extends Dog {
    public String rescueCenter;
    
   public RescueDog(String dogBreed, int age, double weight, String size, String temperament, String rescueCenter) {
       super(dogBreed, age, weight, size, temperament);
       this.rescueCenter = rescueCenter;
    }
   
   public String getRescueCenter() {
       return rescueCenter;
   }
   
   public void setRescueCenter(String rescueCenter) {
       this.rescueCenter = rescueCenter;
   }
    
    
}
