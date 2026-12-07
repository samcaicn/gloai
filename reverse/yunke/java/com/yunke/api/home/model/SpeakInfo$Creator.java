package com.yunke.api.home.model;
public final class SpeakInfo$Creator implements android.os.Parcelable$Creator {

    public SpeakInfo$Creator()
    {
        return;
    }

    public final com.yunke.api.home.model.SpeakInfo createFromParcel(android.os.Parcel p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "parcel");
        return new com.yunke.api.home.model.SpeakInfo(p20.readInt(), p20.readString(), p20.readString(), p20.readString(), p20.readInt(), p20.readString(), p20.readString(), p20.readString(), p20.readString(), p20.readString(), p20.readString(), p20.readString(), p20.readString(), p20.readString(), p20.readString(), p20.readString(), p20.readString());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.home.model.SpeakInfo[] newArray(int p1)
    {
        this = new com.yunke.api.home.model.SpeakInfo[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
