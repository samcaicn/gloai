package com.yunke.shenlanvoice.model;
public class CustomerModel {
    private String cellPhone;
    private String clueId;
    private String customerName;
    private String id;
    private String remark;

    public CustomerModel()
    {
        return;
    }

    public String getCellPhone()
    {
        return this.cellPhone;
    }

    public String getClueId()
    {
        return this.clueId;
    }

    public String getCustomerName()
    {
        return this.customerName;
    }

    public String getId()
    {
        return this.id;
    }

    public String getRemark()
    {
        return this.remark;
    }

    public void setCellPhone(String p1)
    {
        this.cellPhone = p1;
        return;
    }

    public void setClueId(String p1)
    {
        this.clueId = p1;
        return;
    }

    public void setCustomerName(String p1)
    {
        this.customerName = p1;
        return;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setRemark(String p1)
    {
        this.remark = p1;
        return;
    }
}
