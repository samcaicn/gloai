package com.yunke.common.net.entity;
public class SaleProgressEntity implements x2.b {
    private boolean checked;
    private String customerId;
    private int id;
    private String name;

    public SaleProgressEntity()
    {
        return;
    }

    public String getCustomerId()
    {
        return this.customerId;
    }

    public int getId()
    {
        return this.id;
    }

    public String getName()
    {
        return this.name;
    }

    public boolean isChecked()
    {
        return this.checked;
    }

    public void setChecked(boolean p1)
    {
        this.checked = p1;
        return;
    }

    public void setCustomerId(String p1)
    {
        this.customerId = p1;
        return;
    }

    public void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public void setName(String p1)
    {
        this.name = p1;
        return;
    }
}
