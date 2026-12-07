package com.yunke.whats4b.bean;
public class CustomerModel implements android.os.Parcelable, java.io.Serializable {
    public static final android.os.Parcelable$Creator CREATOR = None;
    private static final long serialVersionUID = 17688284570902693202;
    private String NameSort;
    private String cellPhone;
    private String comType;
    private String company;
    private Integer custLevel;
    private String customerName;
    private String id;
    private String position;
    private Integer progress;
    private Integer qixinMatch;
    private boolean select;
    private String tracerIsReadModify;

    static CustomerModel()
    {
        com.yunke.whats4b.bean.CustomerModel.CREATOR = new com.yunke.whats4b.bean.CustomerModel$1();
        return;
    }

    public CustomerModel()
    {
        this.select = 0;
        return;
    }

    public CustomerModel(android.os.Parcel p2)
    {
        this.select = 0;
        this.id = p2.readString();
        this.customerName = p2.readString();
        this.cellPhone = p2.readString();
        this.company = p2.readString();
        this.position = p2.readString();
        this.NameSort = p2.readString();
        return;
    }

    public int describeContents()
    {
        return 0;
    }

    public String getCellPhone()
    {
        return this.cellPhone;
    }

    public String getComType()
    {
        return this.comType;
    }

    public String getCompany()
    {
        return this.company;
    }

    public Integer getCustLevel()
    {
        return this.custLevel;
    }

    public String getCustomerName()
    {
        return this.customerName;
    }

    public String getId()
    {
        return this.id;
    }

    public String getNameSort()
    {
        return this.NameSort;
    }

    public String getPosition()
    {
        return this.position;
    }

    public Integer getProgress()
    {
        return this.progress;
    }

    public Integer getQixinMatch()
    {
        return this.qixinMatch;
    }

    public String getTracerIsReadModify()
    {
        return this.tracerIsReadModify;
    }

    public boolean isSelect()
    {
        return this.select;
    }

    public void setCellPhone(String p1)
    {
        this.cellPhone = p1;
        return;
    }

    public void setComType(String p1)
    {
        this.comType = p1;
        return;
    }

    public void setCompany(String p1)
    {
        this.company = p1;
        return;
    }

    public void setCustLevel(Integer p1)
    {
        this.custLevel = p1;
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

    public void setNameSort(String p1)
    {
        this.NameSort = p1;
        return;
    }

    public void setPosition(String p1)
    {
        this.position = p1;
        return;
    }

    public void setProgress(Integer p1)
    {
        this.progress = p1;
        return;
    }

    public void setQixinMatch(Integer p1)
    {
        this.qixinMatch = p1;
        return;
    }

    public void setSelect(boolean p1)
    {
        this.select = p1;
        return;
    }

    public void setTracerIsReadModify(String p1)
    {
        this.tracerIsReadModify = p1;
        return;
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        p1.writeString(this.id);
        p1.writeString(this.customerName);
        p1.writeString(this.cellPhone);
        p1.writeString(this.company);
        p1.writeString(this.position);
        p1.writeString(this.NameSort);
        return;
    }
}
