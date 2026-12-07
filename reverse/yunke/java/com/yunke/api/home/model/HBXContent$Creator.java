package com.yunke.api.home.model;
public final class HBXContent$Creator implements android.os.Parcelable$Creator {

    public HBXContent$Creator()
    {
        return;
    }

    public final com.yunke.api.home.model.HBXContent createFromParcel(android.os.Parcel p3)
    {
        Integer v1_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "parcel");
        com.yunke.api.home.model.HBXContent v2_1 = new com.yunke.api.home.model.HBXContent;
        String v0 = p3.readString();
        if (p3.readInt() != 0) {
            v1_0 = Integer.valueOf(p3.readInt());
        } else {
            v1_0 = 0;
        }
        v2_1(v0, v1_0, p3.readString());
        return v2_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.home.model.HBXContent[] newArray(int p1)
    {
        this = new com.yunke.api.home.model.HBXContent[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
