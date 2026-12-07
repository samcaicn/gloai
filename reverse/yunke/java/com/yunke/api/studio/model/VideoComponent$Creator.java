package com.yunke.api.studio.model;
public final class VideoComponent$Creator implements android.os.Parcelable$Creator {

    public VideoComponent$Creator()
    {
        return;
    }

    public final com.yunke.api.studio.model.VideoComponent createFromParcel(android.os.Parcel p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "parcel");
        String v1 = p13.readString();
        String v2 = p13.readString();
        int v12_3 = p13.readInt();
        java.util.ArrayList v3_1 = new java.util.ArrayList(v12_3);
        int v4_0 = 0;
        while (v4_0 != v12_3) {
            v3_1.add(com.yunke.api.live.model.VideoInfo.CREATOR.createFromParcel(p13));
            v4_0++;
        }
        int v12_2;
        int v4_1 = 1;
        if (p13.readInt() == 0) {
            v12_2 = 1;
            v4_1 = 0;
        } else {
            v12_2 = 1;
        }
        int v5_1;
        if (p13.readInt() == 0) {
            v5_1 = 0;
        } else {
            v5_1 = v12_2;
        }
        int v8_1;
        float v6 = p13.readFloat();
        float v7 = p13.readFloat();
        if (p13.readInt() == 0) {
            v8_1 = 0;
        } else {
            v8_1 = v12_2;
        }
        int v9_1;
        if (p13.readInt() == 0) {
            v9_1 = 0;
        } else {
            v9_1 = v12_2;
        }
        int v10_1;
        if (p13.readInt() == 0) {
            v10_1 = 0;
        } else {
            v10_1 = v12_2;
        }
        return new com.yunke.api.studio.model.VideoComponent(v1, v2, v3_1, v4_1, v5_1, v6, v7, v8_1, v9_1, v10_1, p13.readInt());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.studio.model.VideoComponent[] newArray(int p1)
    {
        this = new com.yunke.api.studio.model.VideoComponent[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
