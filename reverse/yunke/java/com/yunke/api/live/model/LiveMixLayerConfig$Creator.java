package com.yunke.api.live.model;
public final class LiveMixLayerConfig$Creator implements android.os.Parcelable$Creator {

    public LiveMixLayerConfig$Creator()
    {
        return;
    }

    public final com.yunke.api.live.model.LiveMixLayerConfig createFromParcel(android.os.Parcel p9)
    {
        int v4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "parcel");
        com.yunke.api.live.model.LayerItemInfo v8_1 = com.yunke.api.live.model.LayerItemInfo.CREATOR;
        com.yunke.api.live.model.LayerItemInfo v2_1 = ((com.yunke.api.live.model.LayerItemInfo) v8_1.createFromParcel(p9));
        com.yunke.api.live.model.LayerItemInfo v3_0 = ((com.yunke.api.live.model.LayerItemInfo) v8_1.createFromParcel(p9));
        int v1_0 = 0;
        if (p9.readInt() == 0) {
            v4 = 0;
        } else {
            v4 = 1;
        }
        com.yunke.api.live.model.LayerItemInfo v8_2;
        com.yunke.api.live.model.LayerItemInfo v5_0 = 0;
        if (p9.readInt() != 0) {
            v8_2 = v8_1.createFromParcel(p9);
        } else {
            v8_2 = 0;
        }
        com.yunke.api.live.model.LayerItemInfo v8_3 = ((com.yunke.api.live.model.LayerItemInfo) v8_2);
        if (p9.readInt() != 0) {
            int v0_4 = p9.readInt();
            v5_0 = new java.util.LinkedHashMap(v0_4);
            while (v1_0 != v0_4) {
                v5_0.put(p9.readString(), com.yunke.api.live.model.VideoInfo.CREATOR.createFromParcel(p9));
                v1_0++;
            }
        }
        return new com.yunke.api.live.model.LiveMixLayerConfig(v2_1, v3_0, v4, v8_3, v5_0);
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.live.model.LiveMixLayerConfig[] newArray(int p1)
    {
        this = new com.yunke.api.live.model.LiveMixLayerConfig[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
