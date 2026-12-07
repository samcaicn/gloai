package com.yunke.api.live.model;
public final class LiveActionLayerConfig$Creator implements android.os.Parcelable$Creator {

    public LiveActionLayerConfig$Creator()
    {
        return;
    }

    public final com.yunke.api.live.model.LiveActionLayerConfig createFromParcel(android.os.Parcel p7)
    {
        java.util.ArrayList v3_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "parcel");
        com.yunke.api.live.model.LayerItemInfo v6_3 = ((com.yunke.api.live.model.LayerItemInfo) com.yunke.api.live.model.LayerItemInfo.CREATOR.createFromParcel(p7));
        int v1 = 0;
        com.yunke.api.live.model.LayerItemInfo v2_0 = 0;
        if (p7.readInt() != 0) {
            android.os.Parcelable$Creator v0_0 = p7.readInt();
            v3_1 = new java.util.ArrayList(v0_0);
            int v4_0 = 0;
            while (v4_0 != v0_0) {
                v3_1.add(com.yunke.api.live.model.AudioInfo.CREATOR.createFromParcel(p7));
                v4_0++;
            }
        } else {
            v3_1 = 0;
        }
        int v4_2;
        if (p7.readInt() != 0) {
            android.os.Parcelable$Creator v0_2 = p7.readInt();
            v4_2 = new java.util.ArrayList(v0_2);
            while (v1 != v0_2) {
                v4_2.add(com.yunke.api.live.model.AudioInfo.CREATOR.createFromParcel(p7));
                v1++;
            }
        } else {
            v4_2 = 0;
        }
        if (p7.readInt() != 0) {
            v2_0 = com.yunke.api.live.model.LayerItemInfo.CREATOR.createFromParcel(p7);
        }
        return new com.yunke.api.live.model.LiveActionLayerConfig(v6_3, v3_1, v4_2, ((com.yunke.api.live.model.LayerItemInfo) v2_0));
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.live.model.LiveActionLayerConfig[] newArray(int p1)
    {
        this = new com.yunke.api.live.model.LiveActionLayerConfig[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
