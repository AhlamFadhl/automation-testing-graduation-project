package model;

public class EmployeeSearchData {
    private String existingEmployeeName;
    private String nonExistingEmployeeName;

    public String getExistingEmployeeName() { return existingEmployeeName; }
    public void setExistingEmployeeName(String existingEmployeeName) { this.existingEmployeeName = existingEmployeeName; }

    public String getNonExistingEmployeeName() { return nonExistingEmployeeName; }
    public void setNonExistingEmployeeName(String nonExistingEmployeeName) { this.nonExistingEmployeeName = nonExistingEmployeeName; }
}