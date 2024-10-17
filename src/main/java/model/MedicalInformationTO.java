
package model;

import java.io.Serializable;
import java.sql.Date;

/**
 *
 * @author Sebastian Velazquez Guillen
 */
public class MedicalInformationTO implements Serializable{
    private int idMedicalInfo;
    private PetTO petMedicalInfo;
    private Date lastVisitMedicalInfo;
    private String vaccineMedicalInfo;
    private String historyMedicalInfo;
    private String descriptionMedicalInfo;

    public MedicalInformationTO() {
    }

    public MedicalInformationTO(int idMedicalInfo, PetTO petMedicalInfo, Date lastVisitMedicalInfo, String vaccineMedicalInfo, String historyMedicalInfo, String descriptionMedicalInfo) {
        this.idMedicalInfo = idMedicalInfo;
        this.petMedicalInfo = petMedicalInfo;
        this.lastVisitMedicalInfo = lastVisitMedicalInfo;
        this.vaccineMedicalInfo = vaccineMedicalInfo;
        this.historyMedicalInfo = historyMedicalInfo;
        this.descriptionMedicalInfo = descriptionMedicalInfo;
    }

    public int getIdMedicalInfo() {
        return idMedicalInfo;
    }

    public void setIdMedicalInfo(int idMedicalInfo) {
        this.idMedicalInfo = idMedicalInfo;
    }

    public PetTO getPetMedicalInfo() {
        return petMedicalInfo;
    }

    public void setPetMedicalInfo(PetTO petMedicalInfo) {
        this.petMedicalInfo = petMedicalInfo;
    }

    public Date getLastVisitMedicalInfo() {
        return lastVisitMedicalInfo;
    }

    public void setLastVisitMedicalInfo(Date lastVisitMedicalInfo) {
        this.lastVisitMedicalInfo = lastVisitMedicalInfo;
    }

    public String getVaccineMedicalInfo() {
        return vaccineMedicalInfo;
    }

    public void setVaccineMedicalInfo(String vaccineMedicalInfo) {
        this.vaccineMedicalInfo = vaccineMedicalInfo;
    }

    public String getHistoryMedicalInfo() {
        return historyMedicalInfo;
    }

    public void setHistoryMedicalInfo(String historyMedicalInfo) {
        this.historyMedicalInfo = historyMedicalInfo;
    }

    public String getDescriptionMedicalInfo() {
        return descriptionMedicalInfo;
    }

    public void setDescriptionMedicalInfo(String descriptionMedicalInfo) {
        this.descriptionMedicalInfo = descriptionMedicalInfo;
    }
    
    
}
