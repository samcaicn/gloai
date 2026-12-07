package com.yunke.api.live.model;
public final class PasterPlayMode$Creator implements android.os.Parcelable$Creator {

    public PasterPlayMode$Creator()
    {
        return;
    }

    public final com.yunke.api.live.model.PasterPlayMode createFromParcel(android.os.Parcel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parcel");
        com.yunke.api.live.model.PasterPlayMode v1_1 = new com.yunke.api.live.model.PasterPlayMode;
        v1_1(p2.readInt(), p2.readInt());
        return v1_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.live.model.PasterPlayMode[] newArray(int p1)
    {
        this = new com.yunke.api.live.model.PasterPlayMode[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
