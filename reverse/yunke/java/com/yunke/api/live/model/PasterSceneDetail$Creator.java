package com.yunke.api.live.model;
public final class PasterSceneDetail$Creator implements android.os.Parcelable$Creator {

    public PasterSceneDetail$Creator()
    {
        return;
    }

    public final com.yunke.api.live.model.PasterSceneDetail createFromParcel(android.os.Parcel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "parcel");
        com.yunke.api.live.model.PasterSceneDetail v3_1 = new com.yunke.api.live.model.PasterSceneDetail;
        v3_1(p4.readString(), p4.readInt(), p4.readString(), p4.readInt());
        return v3_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.live.model.PasterSceneDetail[] newArray(int p1)
    {
        this = new com.yunke.api.live.model.PasterSceneDetail[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
