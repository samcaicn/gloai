package com.yunke.api.rpa.model;
public final class ShopCarByKeyword$Creator implements android.os.Parcelable$Creator {

    public ShopCarByKeyword$Creator()
    {
        return;
    }

    public final com.yunke.api.rpa.model.ShopCarByKeyword createFromParcel(android.os.Parcel p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "parcel");
        java.util.ArrayList v4_1 = p5.createStringArrayList();
        int v0 = p5.readInt();
        java.util.ArrayList v1_1 = new java.util.ArrayList(v0);
        int v2 = 0;
        while (v2 != v0) {
            v1_1.add(Integer.valueOf(p5.readInt()));
            v2++;
        }
        return new com.yunke.api.rpa.model.ShopCarByKeyword(v4_1, v1_1);
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.rpa.model.ShopCarByKeyword[] newArray(int p1)
    {
        this = new com.yunke.api.rpa.model.ShopCarByKeyword[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
