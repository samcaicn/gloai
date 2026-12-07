package com.yunke.home.model.response;
public final class AudioLibrary$Creator implements android.os.Parcelable$Creator {

    public AudioLibrary$Creator()
    {
        return;
    }

    public final com.yunke.home.model.response.AudioLibrary createFromParcel(android.os.Parcel p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "parcel");
        return new com.yunke.home.model.response.AudioLibrary(p8.readString(), p8.readString(), p8.readString(), p8.readLong(), p8.readString());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.response.AudioLibrary[] newArray(int p1)
    {
        this = new com.yunke.home.model.response.AudioLibrary[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
