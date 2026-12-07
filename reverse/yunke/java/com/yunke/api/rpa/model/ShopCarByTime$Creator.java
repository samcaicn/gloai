package com.yunke.api.rpa.model;
public final class ShopCarByTime$Creator implements android.os.Parcelable$Creator {

    public ShopCarByTime$Creator()
    {
        return;
    }

    public final com.yunke.api.rpa.model.ShopCarByTime createFromParcel(android.os.Parcel p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "parcel");
        long v1 = p8.readLong();
        long v3 = p8.readLong();
        int v7_1 = p8.readInt();
        java.util.ArrayList v5_1 = new java.util.ArrayList(v7_1);
        com.yunke.api.rpa.model.ShopCarByTime v0_0 = 0;
        while (v0_0 != v7_1) {
            v5_1.add(Integer.valueOf(p8.readInt()));
            v0_0++;
        }
        return new com.yunke.api.rpa.model.ShopCarByTime(v1, v3, v5_1);
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.rpa.model.ShopCarByTime[] newArray(int p1)
    {
        this = new com.yunke.api.rpa.model.ShopCarByTime[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
