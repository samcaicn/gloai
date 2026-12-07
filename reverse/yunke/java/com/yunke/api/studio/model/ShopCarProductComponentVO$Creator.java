package com.yunke.api.studio.model;
public final class ShopCarProductComponentVO$Creator implements android.os.Parcelable$Creator {

    public ShopCarProductComponentVO$Creator()
    {
        return;
    }

    public final com.yunke.api.studio.model.ShopCarProductComponentVO createFromParcel(android.os.Parcel p4)
    {
        com.yunke.api.live.model.VideoInfo v0_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "parcel");
        com.yunke.api.studio.model.ShopCarProductComponentVO v3_1 = new com.yunke.api.studio.model.ShopCarProductComponentVO;
        com.yunke.api.live.model.AudioInfo v1_1 = 0;
        if (p4.readInt() != 0) {
            v0_0 = com.yunke.api.live.model.VideoInfo.CREATOR.createFromParcel(p4);
        } else {
            v0_0 = 0;
        }
        com.yunke.api.live.model.VideoInfo v0_1 = ((com.yunke.api.live.model.VideoInfo) v0_0);
        if (p4.readInt() != 0) {
            v1_1 = com.yunke.api.live.model.AudioInfo.CREATOR.createFromParcel(p4);
        }
        v3_1(v0_1, ((com.yunke.api.live.model.AudioInfo) v1_1), p4.readString());
        return v3_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.studio.model.ShopCarProductComponentVO[] newArray(int p1)
    {
        this = new com.yunke.api.studio.model.ShopCarProductComponentVO[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
