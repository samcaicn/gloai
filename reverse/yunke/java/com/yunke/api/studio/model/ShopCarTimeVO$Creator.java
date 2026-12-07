package com.yunke.api.studio.model;
public final class ShopCarTimeVO$Creator implements android.os.Parcelable$Creator {

    public ShopCarTimeVO$Creator()
    {
        return;
    }

    public final com.yunke.api.studio.model.ShopCarTimeVO createFromParcel(android.os.Parcel p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "parcel");
        return new com.yunke.api.studio.model.ShopCarTimeVO(p7.readString(), p7.readLong(), p7.readLong());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.studio.model.ShopCarTimeVO[] newArray(int p1)
    {
        this = new com.yunke.api.studio.model.ShopCarTimeVO[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
