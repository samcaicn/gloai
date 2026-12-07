package com.yunke.api.live.model;
public final class LiveVideoLayerConfig$Creator implements android.os.Parcelable$Creator {

    public LiveVideoLayerConfig$Creator()
    {
        return;
    }

    public final com.yunke.api.live.model.LiveVideoLayerConfig createFromParcel(android.os.Parcel p4)
    {
        com.yunke.api.live.model.LayerItemInfo v4_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "parcel");
        com.yunke.api.live.model.LiveVideoLayerConfig v3_1 = new com.yunke.api.live.model.LiveVideoLayerConfig;
        android.os.Parcelable$Creator v0 = com.yunke.api.live.model.LayerItemInfo.CREATOR;
        com.yunke.api.live.model.LayerItemInfo v1_1 = ((com.yunke.api.live.model.LayerItemInfo) v0.createFromParcel(p4));
        if (p4.readInt() != 0) {
            v4_1 = v0.createFromParcel(p4);
        } else {
            v4_1 = 0;
        }
        v3_1(v1_1, ((com.yunke.api.live.model.LayerItemInfo) v4_1));
        return v3_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.live.model.LiveVideoLayerConfig[] newArray(int p1)
    {
        this = new com.yunke.api.live.model.LiveVideoLayerConfig[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
