package com.yunke.api.studio.model;
public final class ShopCarKeywordVO$Creator implements android.os.Parcelable$Creator {

    public ShopCarKeywordVO$Creator()
    {
        return;
    }

    public final com.yunke.api.studio.model.ShopCarKeywordVO createFromParcel(android.os.Parcel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parcel");
        com.yunke.api.studio.model.ShopCarKeywordVO v1_1 = new com.yunke.api.studio.model.ShopCarKeywordVO;
        v1_1(p2.readString(), p2.createStringArrayList());
        return v1_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.studio.model.ShopCarKeywordVO[] newArray(int p1)
    {
        this = new com.yunke.api.studio.model.ShopCarKeywordVO[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
