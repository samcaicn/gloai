package com.yunke.home.model.vo;
public final class ShopCarProductVO$Creator implements android.os.Parcelable$Creator {

    public ShopCarProductVO$Creator()
    {
        return;
    }

    public final com.yunke.home.model.vo.ShopCarProductVO createFromParcel(android.os.Parcel p4)
    {
        com.yunke.home.model.response.VideoLibrary v0_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "parcel");
        com.yunke.home.model.vo.ShopCarProductVO v3_1 = new com.yunke.home.model.vo.ShopCarProductVO;
        com.yunke.home.model.response.AudioLibrary v1_1 = 0;
        if (p4.readInt() != 0) {
            v0_0 = com.yunke.home.model.response.VideoLibrary.CREATOR.createFromParcel(p4);
        } else {
            v0_0 = 0;
        }
        com.yunke.home.model.response.VideoLibrary v0_1 = ((com.yunke.home.model.response.VideoLibrary) v0_0);
        if (p4.readInt() != 0) {
            v1_1 = com.yunke.home.model.response.AudioLibrary.CREATOR.createFromParcel(p4);
        }
        v3_1(v0_1, ((com.yunke.home.model.response.AudioLibrary) v1_1), p4.readString());
        return v3_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.vo.ShopCarProductVO[] newArray(int p1)
    {
        this = new com.yunke.home.model.vo.ShopCarProductVO[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
