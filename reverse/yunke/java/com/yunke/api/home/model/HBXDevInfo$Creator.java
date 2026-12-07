package com.yunke.api.home.model;
public final class HBXDevInfo$Creator implements android.os.Parcelable$Creator {

    public HBXDevInfo$Creator()
    {
        return;
    }

    public final com.yunke.api.home.model.HBXDevInfo createFromParcel(android.os.Parcel p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "parcel");
        return new com.yunke.api.home.model.HBXDevInfo(p7.readString(), p7.readString(), p7.readString(), p7.readLong());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.home.model.HBXDevInfo[] newArray(int p1)
    {
        this = new com.yunke.api.home.model.HBXDevInfo[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
