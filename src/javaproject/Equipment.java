package javaproject;

public class Equipment {

    private int equipmentId;
    private String equipmentName;
    private String identificationNumber;
    private int totalQuantity;
    private int availableQuantity;
    private String equipmentCondition;

    public Equipment(int equipmentId, String equipmentName,
            String identificationNumber, int totalQuantity,
            int availableQuantity, String equipmentCondition) {

        this.equipmentId = equipmentId;
        this.equipmentName = equipmentName;
        this.identificationNumber = identificationNumber;
        this.totalQuantity = totalQuantity;
        this.availableQuantity = availableQuantity;
        this.equipmentCondition = equipmentCondition;
    }

    public int getEquipmentId() {
        return equipmentId;
    }

    public String getEquipmentName() {
        return equipmentName;
    }

    public String getIdentificationNumber() {
        return identificationNumber;
    }

    public int getTotalQuantity() {
        return totalQuantity;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    public String getEquipmentCondition() {
        return equipmentCondition;
    }
}