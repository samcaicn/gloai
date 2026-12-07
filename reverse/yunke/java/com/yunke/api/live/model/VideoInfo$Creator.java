package com.yunke.api.live.model;
public final class VideoInfo$Creator implements android.os.Parcelable$Creator {

    public VideoInfo$Creator()
    {
        return;
    }

    public final com.yunke.api.live.model.VideoInfo createFromParcel(android.os.Parcel p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "parcel");
        return new com.yunke.api.live.model.VideoInfo(p10.readString(), p10.readString(), p10.readString(), p10.readString(), p10.readLong(), p10.readInt(), p10.readInt());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.live.model.VideoInfo[] newArray(int p1)
    {
        this = new com.yunke.api.live.model.VideoInfo[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
