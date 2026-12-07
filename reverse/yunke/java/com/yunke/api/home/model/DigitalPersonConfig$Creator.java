package com.yunke.api.home.model;
public final class DigitalPersonConfig$Creator implements android.os.Parcelable$Creator {

    public DigitalPersonConfig$Creator()
    {
        return;
    }

    public final com.yunke.api.home.model.DigitalPersonConfig createFromParcel(android.os.Parcel p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parcel");
        com.yunke.api.home.model.DigitalPersonConfig v0_1 = new com.yunke.api.home.model.DigitalPersonConfig;
        v0_1(p1.readString());
        return v0_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.home.model.DigitalPersonConfig[] newArray(int p1)
    {
        this = new com.yunke.api.home.model.DigitalPersonConfig[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
