package com.yunke.api.live.model;
public final class LayerItemInfo$Creator implements android.os.Parcelable$Creator {

    public LayerItemInfo$Creator()
    {
        return;
    }

    public final com.yunke.api.live.model.LayerItemInfo createFromParcel(android.os.Parcel p25)
    {
        java.util.ArrayList v1_4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "parcel");
        int v3_3 = p25.readInt();
        int v4 = p25.readInt();
        com.yunke.api.live.model.ScaleType v5 = com.yunke.api.live.model.ScaleType.valueOf(p25.readString());
        float v6 = p25.readFloat();
        float v7 = p25.readFloat();
        float v8 = p25.readFloat();
        int v9 = 1;
        if (p25.readInt() == 0) {
            v1_4 = 1;
            v9 = 0;
        } else {
            v1_4 = 1;
        }
        int v10_1;
        if (p25.readInt() == 0) {
            v10_1 = 0;
        } else {
            v10_1 = v1_4;
        }
        int v19_1;
        com.yunke.api.live.model.LayerItemInfo v2_9;
        float v11 = p25.readFloat();
        float v12 = p25.readFloat();
        float v13 = p25.readFloat();
        int v14 = p25.readInt();
        int v15 = p25.readInt();
        com.yunke.api.live.model.LayerType v16_1 = com.yunke.api.live.model.LayerType.valueOf(p25.readString());
        if (p25.readInt() != 0) {
            java.util.ArrayList v1_5 = p25.readInt();
            v2_9 = new java.util.ArrayList(v1_5);
            v19_1 = v3_3;
            int v3_4 = 0;
            while (v3_4 != v1_5) {
                java.util.ArrayList v20_1 = v1_5;
                v2_9.add(com.yunke.api.live.model.VideoInfo.CREATOR.createFromParcel(p25));
                v3_4++;
                v1_5 = v20_1;
            }
        } else {
            v19_1 = v3_3;
            v2_9 = 0;
        }
        int v3_6;
        java.util.ArrayList v20_2;
        if (p25.readInt() != 0) {
            java.util.ArrayList v1_9 = p25.readInt();
            v3_6 = new java.util.ArrayList(v1_9);
            v20_2 = v2_9;
            com.yunke.api.live.model.LayerItemInfo v2_10 = 0;
            while (v2_10 != v1_9) {
                java.util.ArrayList v21_1 = v1_9;
                v3_6.add(com.yunke.api.live.model.AudioInfo.CREATOR.createFromParcel(p25));
                v2_10++;
                v1_9 = v21_1;
            }
        } else {
            v20_2 = v2_9;
            v3_6 = 0;
        }
        com.yunke.api.live.model.LayerItemInfo v2_0;
        java.util.ArrayList v21_2;
        if (p25.readInt() != 0) {
            java.util.ArrayList v1_14 = p25.readInt();
            v2_0 = new java.util.ArrayList(v1_14);
            v21_2 = v3_6;
            int v3_7 = 0;
            while (v3_7 != v1_14) {
                int v22_2 = v1_14;
                v2_0.add(com.yunke.api.live.model.AudioInfo.CREATOR.createFromParcel(p25));
                v3_7++;
                v1_14 = v22_2;
            }
        } else {
            v21_2 = v3_6;
            v2_0 = 0;
        }
        java.util.ArrayList v1_2;
        int v22_0;
        int v17_0 = v20_2;
        java.util.ArrayList v20_0 = p25.createStringArrayList();
        if (p25.readInt() != 0) {
            int v3_1 = p25.readInt();
            v1_2 = new java.util.ArrayList(v3_1);
            v22_0 = v2_0;
            com.yunke.api.live.model.LayerItemInfo v2_1 = 0;
            while (v2_1 != v3_1) {
                com.yunke.api.live.model.GreenMattingType v23_0 = v2_1;
                v1_2.add(com.yunke.api.live.model.PasterSceneDetail.CREATOR.createFromParcel(p25));
                v2_1 = (v23_0 + 1);
            }
        } else {
            v22_0 = v2_0;
            v1_2 = 0;
        }
        com.yunke.api.live.model.GreenMattingType v23_1;
        com.yunke.api.live.model.LayerItemInfo v2_5 = com.yunke.api.live.model.GreenMattingType.valueOf(p25.readString());
        if (p25.readInt() == 0) {
            v23_1 = 0;
        } else {
            v23_1 = 1;
        }
        return new com.yunke.api.live.model.LayerItemInfo(v19_1, v4, v5, v6, v7, v8, v9, v10_1, v11, v12, v13, v14, v15, v16_1, v17_0, v21_2, v22_0, v20_0, v1_2, v2_5, v23_1);
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.live.model.LayerItemInfo[] newArray(int p1)
    {
        this = new com.yunke.api.live.model.LayerItemInfo[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
