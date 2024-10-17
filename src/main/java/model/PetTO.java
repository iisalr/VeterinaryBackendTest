
package model;

import java.io.Serializable;
import java.sql.Date;

/**
 *
 * @author Sebastian Velazquez Guillen
 */
public class PetTO implements Serializable{
    private int idPet;
    private String namePet;
    private String speciesPet;
    private Date birthdatePet;
    private String imagePet;
    private UserTO userPet;
    private DetailTO statusPet;

    public PetTO() {
    }

    public PetTO(int idPet, String namePet, String speciesPet, Date birthdatePet, String imagePet, UserTO userPet, DetailTO statusPet) {
        this.idPet = idPet;
        this.namePet = namePet;
        this.speciesPet = speciesPet;
        this.birthdatePet = birthdatePet;
        this.imagePet = imagePet;
        this.userPet = userPet;
        this.statusPet = statusPet;
    }

    public int getIdPet() {
        return idPet;
    }

    public void setIdPet(int idPet) {
        this.idPet = idPet;
    }

    public String getNamePet() {
        return namePet;
    }

    public void setNamePet(String namePet) {
        this.namePet = namePet;
    }

    public String getSpeciesPet() {
        return speciesPet;
    }

    public void setSpeciesPet(String speciesPet) {
        this.speciesPet = speciesPet;
    }

    public Date getBirthdatePet() {
        return birthdatePet;
    }

    public void setBirthdatePet(Date birthdatePet) {
        this.birthdatePet = birthdatePet;
    }

    public String getImagePet() {
        return imagePet;
    }

    public void setImagePet(String imagePet) {
        this.imagePet = imagePet;
    }

    public UserTO getUserPet() {
        return userPet;
    }

    public void setUserPet(UserTO userPet) {
        this.userPet = userPet;
    }

    public DetailTO getStatusPet() {
        return statusPet;
    }

    public void setStatusPet(DetailTO statusPet) {
        this.statusPet = statusPet;
    }
    
    
}
