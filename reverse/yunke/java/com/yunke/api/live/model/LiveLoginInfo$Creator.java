package com.yunke.api.live.model;
public final class LiveLoginInfo$Creator implements android.os.Parcelable$Creator {

    public LiveLoginInfo$Creator()
    {
        return;
    }

    public final com.yunke.api.live.model.LiveLoginInfo createFromParcel(android.os.Parcel p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "parcel");
        return new com.yunke.api.live.model.LiveLoginInfo(p10.readString(), p10.readString(), p10.readString(), p10.readString(), p10.readString(), p10.readString(), p10.readString(), p10.readString());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.live.model.LiveLoginInfo[] newArray(int p1)
    {
        this = new com.yunke.api.live.model.LiveLoginInfo[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
