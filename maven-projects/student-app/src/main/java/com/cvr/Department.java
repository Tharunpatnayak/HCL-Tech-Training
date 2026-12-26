package com.cvr;

public class Department {
    private int deptId;
    private String deptName;
    private String deptHead;
    private String location;
    public Department(int deptId,String deptName,String deptHead,String location){
        this.deptId=deptId;
        this.deptName=deptName;
        this.deptHead=deptHead;
        this.location=location;
    }
    public int getDeptId() {
        return deptId;
    }
    public String getDeptHead() {
        return deptHead;
    }
    public String getDeptName() {
        return deptName;
    }
    public String getLocation() {
        return location;
    }

}
