package com.yunke.api.studio.model;
public final class DigitalPersonComponent$Creator implements android.os.Parcelable$Creator {

    public DigitalPersonComponent$Creator()
    {
        return;
    }

    public final com.yunke.api.studio.model.DigitalPersonComponent createFromParcel(android.os.Parcel p20)
    {
        int v1_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "parcel");
        String v3_0 = p20.readString();
        String v4 = p20.readString();
        int v5 = 1;
        if (p20.readInt() == 0) {
            v1_1 = 1;
            v5 = 0;
        } else {
            v1_1 = 1;
        }
        int v6_1;
        if (p20.readInt() == 0) {
            v6_1 = 0;
        } else {
            v6_1 = v1_1;
        }
        int v9_1;
        int v7 = p20.readInt();
        float v8 = p20.readFloat();
        if (p20.readInt() == 0) {
            v9_1 = 0;
        } else {
            v9_1 = v1_1;
        }
        int v16_1;
        String v10 = p20.readString();
        int v11 = p20.readInt();
        String v12 = p20.readString();
        int v13 = p20.readInt();
        int v14 = p20.readInt();
        int v15 = p20.readInt();
        if (p20.readInt() == 0) {
            v16_1 = 0;
        } else {
            v16_1 = v1_1;
        }
        int v1_2 = p20.readInt();
        com.yunke.api.studio.model.DigitalPersonComponent v2_1 = new java.util.ArrayList(v1_2);
        java.util.ArrayList v17_0 = v3_0;
        String v3_1 = 0;
        while (v3_1 != v1_2) {
            this = v1_2;
            v2_1.add(com.yunke.api.live.model.VideoInfo.CREATOR.createFromParcel(p20));
            v3_1++;
            v1_2 = this;
        }
        return new com.yunke.api.studio.model.DigitalPersonComponent(v17_0, v4, v5, v6_1, v7, v8, v9_1, v10, v11, v12, v13, v14, v15, v16_1, v2_1, p20.readInt());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.studio.model.DigitalPersonComponent[] newArray(int p1)
    {
        this = new com.yunke.api.studio.model.DigitalPersonComponent[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
