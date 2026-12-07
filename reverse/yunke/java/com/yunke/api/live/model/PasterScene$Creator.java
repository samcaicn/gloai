package com.yunke.api.live.model;
public final class PasterScene$Creator implements android.os.Parcelable$Creator {

    public PasterScene$Creator()
    {
        return;
    }

    public final com.yunke.api.live.model.PasterScene createFromParcel(android.os.Parcel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parcel");
        com.yunke.api.live.model.PasterScene v1_1 = new com.yunke.api.live.model.PasterScene;
        v1_1(p2.readString(), p2.readString());
        return v1_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.live.model.PasterScene[] newArray(int p1)
    {
        this = new com.yunke.api.live.model.PasterScene[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
