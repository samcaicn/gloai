package com.yunke.api.live.model;
public final class AudioInfo$Creator implements android.os.Parcelable$Creator {

    public AudioInfo$Creator()
    {
        return;
    }

    public final com.yunke.api.live.model.AudioInfo createFromParcel(android.os.Parcel p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "parcel");
        return new com.yunke.api.live.model.AudioInfo(p8.readString(), p8.readString(), p8.readString(), p8.readString(), p8.readLong());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.live.model.AudioInfo[] newArray(int p1)
    {
        this = new com.yunke.api.live.model.AudioInfo[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
