package com.yunke.home.model.response;
public final class DigitalStreamInfoData$Creator implements android.os.Parcelable$Creator {

    public DigitalStreamInfoData$Creator()
    {
        return;
    }

    public final com.yunke.home.model.response.DigitalStreamInfoData createFromParcel(android.os.Parcel p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "parcel");
        return new com.yunke.home.model.response.DigitalStreamInfoData(p9.readInt(), p9.readString(), p9.readInt(), p9.readInt(), p9.readString(), p9.readInt(), p9.readInt());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.response.DigitalStreamInfoData[] newArray(int p1)
    {
        this = new com.yunke.home.model.response.DigitalStreamInfoData[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
