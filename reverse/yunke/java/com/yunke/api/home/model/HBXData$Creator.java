package com.yunke.api.home.model;
public final class HBXData$Creator implements android.os.Parcelable$Creator {

    public HBXData$Creator()
    {
        return;
    }

    public final com.yunke.api.home.model.HBXData createFromParcel(android.os.Parcel p2)
    {
        com.yunke.api.home.model.HBXContent v0_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parcel");
        com.yunke.api.home.model.HBXData v1_1 = new com.yunke.api.home.model.HBXData;
        if (p2.readInt() != 0) {
            v0_3 = com.yunke.api.home.model.HBXContent.CREATOR.createFromParcel(p2);
        } else {
            v0_3 = 0;
        }
        v1_1(((com.yunke.api.home.model.HBXContent) v0_3), p2.readString());
        return v1_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.home.model.HBXData[] newArray(int p1)
    {
        this = new com.yunke.api.home.model.HBXData[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
