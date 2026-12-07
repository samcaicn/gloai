package com.yunke.whats4b.bean;
public class CallLog implements android.os.Parcelable, java.io.Serializable {
    public static final android.os.Parcelable$Creator CREATOR = None;
    private static final long serialVersionUID = 17488284563902693197;
    private String _id;
    private String company;
    private String data_type;
    private String date;
    private String dayGroup;
    private java.util.ArrayList deleteIdList;
    private String geocoded_location;
    private String name;
    private boolean needHide;
    private boolean needNet;
    private String number;
    private String title;
    private java.util.ArrayList typeList;

    static CallLog()
    {
        com.yunke.whats4b.bean.CallLog.CREATOR = new com.yunke.whats4b.bean.CallLog$1();
        return;
    }

    public CallLog()
    {
        this.typeList = new java.util.ArrayList();
        this.deleteIdList = new java.util.ArrayList();
        return;
    }

    public CallLog(android.os.Parcel p4)
    {
        java.util.ArrayList v0_11;
        this.typeList = new java.util.ArrayList();
        this.deleteIdList = new java.util.ArrayList();
        this._id = p4.readString();
        this.name = p4.readString();
        this.number = p4.readString();
        this.company = p4.readString();
        this.title = p4.readString();
        this.dayGroup = p4.readString();
        this.date = p4.readString();
        this.data_type = p4.readString();
        this.geocoded_location = p4.readString();
        ClassLoader v1_0 = 1;
        if (p4.readByte() == 0) {
            v0_11 = 0;
        } else {
            v0_11 = 1;
        }
        this.needNet = v0_11;
        if (p4.readByte() == 0) {
            v1_0 = 0;
        }
        this.needHide = v1_0;
        p4.readStringList(this.deleteIdList);
        p4.readList(this.typeList, Integer.getClassLoader());
        return;
    }

    public int describeContents()
    {
        return 0;
    }

    public String getCompany()
    {
        return this.company;
    }

    public String getData_type()
    {
        return this.data_type;
    }

    public String getDate()
    {
        return this.date;
    }

    public String getDayGroup()
    {
        return this.dayGroup;
    }

    public java.util.ArrayList getDeleteIdList()
    {
        return this.deleteIdList;
    }

    public String getGeocoded_location()
    {
        return this.geocoded_location;
    }

    public String getName()
    {
        return this.name;
    }

    public String getNumber()
    {
        return this.number;
    }

    public String getTitle()
    {
        return this.title;
    }

    public java.util.ArrayList getTypeList()
    {
        return this.typeList;
    }

    public String get_id()
    {
        return this._id;
    }

    public boolean isNeedHide()
    {
        return this.needHide;
    }

    public boolean isNeedNet()
    {
        return this.needNet;
    }

    public void setCompany(String p1)
    {
        this.company = p1;
        return;
    }

    public void setData_type(String p1)
    {
        this.data_type = p1;
        return;
    }

    public void setDate(String p1)
    {
        this.date = p1;
        return;
    }

    public void setDayGroup(String p1)
    {
        this.dayGroup = p1;
        return;
    }

    public void setDeleteIdList(java.util.ArrayList p1)
    {
        this.deleteIdList = p1;
        return;
    }

    public void setGeocoded_location(String p1)
    {
        this.geocoded_location = p1;
        return;
    }

    public void setName(String p1)
    {
        this.name = p1;
        return;
    }

    public void setNeedHide(boolean p1)
    {
        this.needHide = p1;
        return;
    }

    public void setNeedNet(boolean p1)
    {
        this.needNet = p1;
        return;
    }

    public void setNumber(String p1)
    {
        this.number = p1;
        return;
    }

    public void setTitle(String p1)
    {
        this.title = p1;
        return;
    }

    public void setTypeList(java.util.ArrayList p1)
    {
        this.typeList = p1;
        return;
    }

    public void set_id(String p1)
    {
        this._id = p1;
        return;
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        p1.writeString(this._id);
        p1.writeString(this.name);
        p1.writeString(this.number);
        p1.writeString(this.company);
        p1.writeString(this.title);
        p1.writeString(this.dayGroup);
        p1.writeString(this.date);
        p1.writeString(this.data_type);
        p1.writeString(this.geocoded_location);
        p1.writeByte(this.needNet);
        p1.writeByte(this.needHide);
        p1.writeStringList(this.deleteIdList);
        p1.writeList(this.typeList);
        return;
    }
}
