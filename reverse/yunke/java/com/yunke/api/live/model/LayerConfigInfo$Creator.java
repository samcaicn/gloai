package com.yunke.api.live.model;
public final class LayerConfigInfo$Creator implements android.os.Parcelable$Creator {

    public LayerConfigInfo$Creator()
    {
        return;
    }

    public final com.yunke.api.live.model.LayerConfigInfo createFromParcel(android.os.Parcel p22)
    {
        int v0_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "parcel");
        String v2 = p22.readString();
        String v3 = p22.readString();
        String v4 = p22.readString();
        String v5 = p22.readString();
        int v6 = p22.readInt();
        int v7 = p22.readInt();
        float v8 = p22.readFloat();
        float v9 = p22.readFloat();
        float v10 = p22.readFloat();
        float v11 = p22.readFloat();
        float v12 = p22.readFloat();
        int v13 = 0;
        int v14 = 1;
        if (p22.readInt() == 0) {
            v0_2 = 0;
        } else {
            v0_2 = 0;
            v13 = 1;
        }
        int v15_1;
        if (p22.readInt() == 0) {
            v15_1 = 1;
            v14 = v0_2;
        } else {
            v15_1 = 1;
        }
        int v16_1;
        int v17_1;
        int v15_2;
        int v16_0 = p22.readInt();
        if (p22.readInt() == 0) {
            v17_1 = v15_1;
            v15_2 = v16_0;
            v16_1 = v0_2;
        } else {
            v17_1 = v15_1;
            v15_2 = v16_0;
            v16_1 = v17_1;
        }
        int v17_2;
        int v18_1;
        int v18_0 = p22.readString();
        if (p22.readInt() == 0) {
            v17_2 = v18_0;
            v18_1 = v0_2;
        } else {
            v18_1 = v17_1;
            v17_2 = v18_0;
        }
        return new com.yunke.api.live.model.LayerConfigInfo(v2, v3, v4, v5, v6, v7, v8, v9, v10, v11, v12, v13, v14, v15_2, v16_1, v17_2, v18_1);
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.live.model.LayerConfigInfo[] newArray(int p1)
    {
        this = new com.yunke.api.live.model.LayerConfigInfo[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
