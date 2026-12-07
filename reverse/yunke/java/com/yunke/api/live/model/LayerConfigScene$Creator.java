package com.yunke.api.live.model;
public final class LayerConfigScene$Creator implements android.os.Parcelable$Creator {

    public LayerConfigScene$Creator()
    {
        return;
    }

    public final com.yunke.api.live.model.LayerConfigScene createFromParcel(android.os.Parcel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "parcel");
        int v3_1 = p4.readInt();
        java.util.ArrayList v0_1 = new java.util.ArrayList(v3_1);
        int v1_1 = 0;
        while (v1_1 != v3_1) {
            v0_1.add(com.yunke.api.live.model.LayerConfigInfo.CREATOR.createFromParcel(p4));
            v1_1++;
        }
        return new com.yunke.api.live.model.LayerConfigScene(v0_1, p4.readInt(), p4.readInt(), p4.readInt());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.live.model.LayerConfigScene[] newArray(int p1)
    {
        this = new com.yunke.api.live.model.LayerConfigScene[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
