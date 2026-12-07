package com.yunke.home.model.response;
public final class VideoLibrary$Creator implements android.os.Parcelable$Creator {

    public VideoLibrary$Creator()
    {
        return;
    }

    public final com.yunke.home.model.response.VideoLibrary createFromParcel(android.os.Parcel p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "parcel");
        return new com.yunke.home.model.response.VideoLibrary(p10.readString(), p10.readString(), p10.readString(), p10.readLong(), p10.readInt(), p10.readInt(), p10.readString());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.response.VideoLibrary[] newArray(int p1)
    {
        this = new com.yunke.home.model.response.VideoLibrary[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
