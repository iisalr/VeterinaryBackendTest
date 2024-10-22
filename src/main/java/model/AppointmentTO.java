
package model;

import java.io.Serializable;
import java.sql.Date;

/**
 *
 * @author Sebastian Velazquez Guillen
 */
public class AppointmentTO implements Serializable{
    private int idAppointment;
    private UserTO userAppointment;
    private DetailTO petAppointment;
    private Date dateAppointment;
    private DetailTO typeAppointment;
    private DetailTO statusAppointment;
    private String vaccineInformationAppointment;

    public AppointmentTO() {
    }

    public AppointmentTO(int idAppointment, UserTO userAppointment, DetailTO petAppointment, Date dateAppointment, DetailTO typeAppointment, DetailTO statusAppointment, String vaccineInformationAppointment) {
        this.idAppointment = idAppointment;
        this.userAppointment = userAppointment;
        this.petAppointment = petAppointment;
        this.dateAppointment = dateAppointment;
        this.typeAppointment = typeAppointment;
        this.statusAppointment = statusAppointment;
        this.vaccineInformationAppointment = vaccineInformationAppointment;
    }

    public int getIdAppointment() {
        return idAppointment;
    }

    public void setIdAppointment(int idAppointment) {
        this.idAppointment = idAppointment;
    }

    public UserTO getUserAppointment() {
        return userAppointment;
    }

    public void setUserAppointment(UserTO userAppointment) {
        this.userAppointment = userAppointment;
    }

    public DetailTO getPetAppointment() {
        return petAppointment;
    }

    public void setPetAppointment(DetailTO petAppointment) {
        this.petAppointment = petAppointment;
    }

    public Date getDateAppointment() {
        return dateAppointment;
    }

    public void setDateAppointment(Date dateAppointment) {
        this.dateAppointment = dateAppointment;
    }

    public DetailTO getStatusAppointment() {
        return statusAppointment;
    }

    public void setStatusAppointment(DetailTO statusAppointment) {
        this.statusAppointment = statusAppointment;
    }

    public String getVaccineInformationAppointment() {
        return vaccineInformationAppointment;
    }

    public void setVaccineInformationAppointment(String vaccineInformationAppointment) {
        this.vaccineInformationAppointment = vaccineInformationAppointment;
    }

    public DetailTO getTypeAppointment() {
        return typeAppointment;
    }

    public void setTypeAppointment(DetailTO typeAppointment) {
        this.typeAppointment = typeAppointment;
    }
}
