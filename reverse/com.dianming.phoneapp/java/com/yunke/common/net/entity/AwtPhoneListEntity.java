package com.yunke.common.net.entity;
public class AwtPhoneListEntity implements x2.b {
    private String cellPhone;
    private String clueDetailUrl;
    private int index;
    private boolean isEdit;
    private int refType;

    public AwtPhoneListEntity()
    {
        return;
    }

    public String getCellPhone()
    {
        return this.cellPhone;
    }

    public String getClueDetailUrl()
    {
        return this.clueDetailUrl;
    }

    public int getIndex()
    {
        return this.index;
    }

    public int getRefType()
    {
        return this.refType;
    }

    public boolean isEdit()
    {
        return this.isEdit;
    }

    public void setCellPhone(String p1)
    {
        this.cellPhone = p1;
        return;
    }

    public void setClueDetailUrl(String p1)
    {
        this.clueDetailUrl = p1;
        return;
    }

    public void setEdit(boolean p1)
    {
        this.isEdit = p1;
        return;
    }

    public void setIndex(int p1)
    {
        this.index = p1;
        return;
    }

    public void setRefType(int p1)
    {
        this.refType = p1;
        return;
    }
}
