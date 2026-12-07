package com.yunke.helper.task.data;
public class LabelEntity implements android.os.Parcelable, x2.b {
    public static final android.os.Parcelable$Creator CREATOR;
    private Boolean flag;
    private String id;
    private String labelCount;
    private java.util.Set labelFriends;
    private String labelName;

    static LabelEntity()
    {
        com.yunke.helper.task.data.LabelEntity.CREATOR = new com.yunke.helper.task.data.LabelEntity$a();
        return;
    }

    public LabelEntity()
    {
        this.flag = Boolean.FALSE;
        return;
    }

    protected LabelEntity(android.os.Parcel p2)
    {
        this.flag = Boolean.FALSE;
        this.id = p2.readString();
        this.labelName = p2.readString();
        this.flag = ((Boolean) p2.readValue(Boolean.getClassLoader()));
        return;
    }

    public int describeContents()
    {
        return 0;
    }

    public Boolean getFlag()
    {
        return this.flag;
    }

    public String getId()
    {
        return this.id;
    }

    public String getLabelCount()
    {
        return this.labelCount;
    }

    public java.util.Set getLabelFriends()
    {
        return this.labelFriends;
    }

    public String getLabelName()
    {
        return this.labelName;
    }

    public void readFromParcel(android.os.Parcel p2)
    {
        this.id = p2.readString();
        this.labelName = p2.readString();
        this.flag = ((Boolean) p2.readValue(Boolean.getClassLoader()));
        return;
    }

    public void setFlag(Boolean p1)
    {
        this.flag = p1;
        return;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setLabelCount(String p1)
    {
        this.labelCount = p1;
        return;
    }

    public void setLabelFriends(java.util.Set p1)
    {
        this.labelFriends = p1;
        return;
    }

    public void setLabelName(String p1)
    {
        this.labelName = p1;
        return;
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        p1.writeString(this.id);
        p1.writeString(this.labelName);
        p1.writeValue(this.flag);
        return;
    }
}
