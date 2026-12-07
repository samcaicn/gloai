package com.yunke.api.live.model;
public final class LiveGreenLayerConfig$Creator implements android.os.Parcelable$Creator {

    public LiveGreenLayerConfig$Creator()
    {
        return;
    }

    public final com.yunke.api.live.model.LiveGreenLayerConfig createFromParcel(android.os.Parcel p6)
    {
        com.yunke.api.live.model.LayerItemInfo v0_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "parcel");
        com.yunke.api.live.model.LiveGreenLayerConfig v5_1 = new com.yunke.api.live.model.LiveGreenLayerConfig;
        com.yunke.api.live.model.LayerItemInfo v1_0 = 0;
        if (p6.readInt() != 0) {
            v0_0 = com.yunke.api.live.model.LayerItemInfo.CREATOR.createFromParcel(p6);
        } else {
            v0_0 = 0;
        }
        com.yunke.api.live.model.LayerItemInfo v0_1 = ((com.yunke.api.live.model.LayerItemInfo) v0_0);
        android.os.Parcelable$Creator v2 = com.yunke.api.live.model.LayerItemInfo.CREATOR;
        com.yunke.api.live.model.LayerItemInfo v3_1 = ((com.yunke.api.live.model.LayerItemInfo) v2.createFromParcel(p6));
        if (p6.readInt() != 0) {
            v1_0 = v2.createFromParcel(p6);
        }
        v5_1(v0_1, v3_1, ((com.yunke.api.live.model.LayerItemInfo) v1_0), p6.readString());
        return v5_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.live.model.LiveGreenLayerConfig[] newArray(int p1)
    {
        this = new com.yunke.api.live.model.LiveGreenLayerConfig[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
