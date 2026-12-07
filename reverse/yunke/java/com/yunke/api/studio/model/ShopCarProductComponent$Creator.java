package com.yunke.api.studio.model;
public final class ShopCarProductComponent$Creator implements android.os.Parcelable$Creator {

    public ShopCarProductComponent$Creator()
    {
        return;
    }

    public final com.yunke.api.studio.model.ShopCarProductComponent createFromParcel(android.os.Parcel p4)
    {
        String v3_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "parcel");
        if (p4.readInt() != 0) {
            String v3_3 = p4.readInt();
            String v0_2 = new java.util.ArrayList(v3_3);
            int v1_0 = 0;
            while (v1_0 != v3_3) {
                v0_2.add(com.yunke.api.studio.model.ShopCarProductComponentVO.CREATOR.createFromParcel(p4));
                v1_0++;
            }
            v3_1 = v0_2;
        } else {
            v3_1 = 0;
        }
        return new com.yunke.api.studio.model.ShopCarProductComponent(v3_1, p4.readString(), p4.readString());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.studio.model.ShopCarProductComponent[] newArray(int p1)
    {
        this = new com.yunke.api.studio.model.ShopCarProductComponent[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
