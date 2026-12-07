package com.yunke.api.rpa.model;
public final class ShopCarRule$Creator implements android.os.Parcelable$Creator {

    public ShopCarRule$Creator()
    {
        return;
    }

    public final com.yunke.api.rpa.model.ShopCarRule createFromParcel(android.os.Parcel p12)
    {
        java.util.ArrayList v5;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "parcel");
        int v0 = 0;
        java.util.ArrayList v1_0 = 0;
        if (p12.readInt() != 0) {
            int v11_9 = p12.readInt();
            Object v2_0 = new java.util.ArrayList(v11_9);
            int v3_0 = 0;
            while (v3_0 != v11_9) {
                v2_0.add(com.yunke.api.rpa.model.ShopCarByMaterial.CREATOR.createFromParcel(p12));
                v3_0++;
            }
            v5 = v2_0;
        } else {
            v5 = 0;
        }
        java.util.ArrayList v7;
        com.yunke.api.rpa.model.MaterialType v6 = com.yunke.api.rpa.model.MaterialType.valueOf(p12.readString());
        if (p12.readInt() != 0) {
            int v11_3 = p12.readInt();
            Object v2_2 = new java.util.ArrayList(v11_3);
            int v3_1 = 0;
            while (v3_1 != v11_3) {
                v2_2.add(com.yunke.api.rpa.model.ShopCarByKeyword.CREATOR.createFromParcel(p12));
                v3_1++;
            }
            v7 = v2_2;
        } else {
            v7 = 0;
        }
        java.util.ArrayList v8;
        if (p12.readInt() != 0) {
            int v11_6 = p12.readInt();
            Object v2_4 = new java.util.ArrayList(v11_6);
            int v3_2 = 0;
            while (v3_2 != v11_6) {
                v2_4.add(com.yunke.api.rpa.model.ShopCarByTime.CREATOR.createFromParcel(p12));
                v3_2++;
            }
            v8 = v2_4;
        } else {
            v8 = 0;
        }
        int v9 = p12.readInt();
        if (p12.readInt() != 0) {
            int v11_8 = p12.readInt();
            v1_0 = new java.util.ArrayList(v11_8);
            while (v0 != v11_8) {
                v1_0.add(com.yunke.api.rpa.model.DigitalGoodsBinding.CREATOR.createFromParcel(p12));
                v0++;
            }
        }
        return new com.yunke.api.rpa.model.ShopCarRule(v5, v6, v7, v8, v9, v1_0);
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.rpa.model.ShopCarRule[] newArray(int p1)
    {
        this = new com.yunke.api.rpa.model.ShopCarRule[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
