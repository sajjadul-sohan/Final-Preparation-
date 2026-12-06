
package csc213.finalexam_3_2521769;

import java.io.Serializable;

public class TollPlazaVehicleTag implements Serializable {

    final private int tagID;
    private float balance;
    final private int vechicleRegNo;
    private String vehicleType;
    private float tagMaintanceFee;
    private boolean UtilityVehicle;
    private boolean GovtVehicle;

    public TollPlazaVehicleTag(
            int tagID,
            int vechicleRegNo,
            float balance,
            String vehicleType,
            float tagMaintanceFee,
            boolean utilityVehicle,
            boolean govtVehicle) {

        this.tagID = tagID;
        this.vechicleRegNo = vechicleRegNo;
        this.balance = balance;
        this.vehicleType = vehicleType;
        this.tagMaintanceFee = tagMaintanceFee;
        UtilityVehicle = utilityVehicle;
        GovtVehicle = govtVehicle;
    }

    public int getTagID() {
        return tagID;
    }

    public float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }

    public int getVechicleRegNo() {
        return vechicleRegNo;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public float getTagMaintanceFee() {
        return tagMaintanceFee;
    }

    public void setTagMaintanceFee(float tagMaintanceFee) {
        this.tagMaintanceFee = tagMaintanceFee;
    }

    public boolean isUtilityVehicle() {
        return UtilityVehicle;
    }

    public void setUtilityVehicle(boolean utilityVehicle) {
        UtilityVehicle = utilityVehicle;
    }

    public boolean isGovtVehicle() {
        return GovtVehicle;
    }

    public void setGovtVehicle(boolean govtVehicle) {
        GovtVehicle = govtVehicle;
    }

    public float getTagMaintananceFee() {

        float maintenanceFee = 0;

        if (this.UtilityVehicle) {
            maintenanceFee = 0;

        } else if (this.GovtVehicle && !this.UtilityVehicle) {
            maintenanceFee = this.tagMaintanceFee * 0.5f;

        } else {
            maintenanceFee = this.tagMaintanceFee;
        }

        return maintenanceFee;
    }

    @Override
    public String toString() {
        return "TollPlazaVehicleTag{" +
                "tagID=" + tagID +
                ", balance=" + balance +
                ", vechicleRegNo=" + vechicleRegNo +
                ", vehicleType='" + vehicleType + '\'' +
                ", tagMaintanceFee=" + tagMaintanceFee +
                ", UtilityVehicle=" + UtilityVehicle +
                ", GovtVehicle=" + GovtVehicle +
                '}';
    }
}
