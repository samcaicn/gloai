package com.yunke.common.net.entity;
public class NameIdEntity implements x2.b, android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private String id;
    private String name;

    static NameIdEntity()
    {
        com.yunke.common.net.entity.NameIdEntity.CREATOR = new com.yunke.common.net.entity.NameIdEntity$1();
        return;
    }

    public NameIdEntity()
    {
        return;
    }

    protected NameIdEntity(android.os.Parcel p2)
    {
        this.id = p2.readString();
        this.name = p2.readString();
        return;
    }

    public NameIdEntity(String p1, String p2)
    {
        this.name = p1;
        this.id = p2;
        return;
    }

    public int describeContents()
    {
        return 0;
    }

    public String getId()
    {
        return this.id;
    }

    public String getName()
    {
        return this.name;
    }

    public void readFromParcel(android.os.Parcel p2)
    {
        this.id = p2.readString();
        this.name = p2.readString();
        return;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setName(String p1)
    {
        this.name = p1;
        return;
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        p1.writeString(this.id);
        p1.writeString(this.name);
        return;
    }
}
