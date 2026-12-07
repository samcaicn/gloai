package com.yunke.api.rpa.model;
public final class DigitalGoodsBinding$Creator implements android.os.Parcelable$Creator {

    public DigitalGoodsBinding$Creator()
    {
        return;
    }

    public final com.yunke.api.rpa.model.DigitalGoodsBinding createFromParcel(android.os.Parcel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "parcel");
        com.yunke.api.rpa.model.DigitalGoodsBinding v3_1 = new com.yunke.api.rpa.model.DigitalGoodsBinding;
        v3_1(p4.readString(), p4.readString(), p4.readString(), p4.readString());
        return v3_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.rpa.model.DigitalGoodsBinding[] newArray(int p1)
    {
        this = new com.yunke.api.rpa.model.DigitalGoodsBinding[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
