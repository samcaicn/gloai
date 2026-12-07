package com.yunke.api.live.model;
public final class TaskInfo$Creator implements android.os.Parcelable$Creator {

    public TaskInfo$Creator()
    {
        return;
    }

    public final com.yunke.api.live.model.TaskInfo createFromParcel(android.os.Parcel p37)
    {
        Float v10;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p37, "parcel");
        int v3_4 = p37.readLong();
        String v5_1 = p37.readString();
        String v6 = p37.readString();
        long v7 = p37.readLong();
        int v9 = p37.readInt();
        if (p37.readInt() != 0) {
            v10 = Float.valueOf(p37.readFloat());
        } else {
            v10 = 0;
        }
        com.yunke.api.live.model.PasterPlayMode v12_2;
        if (p37.readInt() != 0) {
            int v1_13 = p37.readInt();
            v12_2 = new java.util.ArrayList(v1_13);
            String v13_0 = 0;
            while (v13_0 != v1_13) {
                v12_2.add(com.yunke.api.live.model.PasterScene.CREATOR.createFromParcel(p37));
                v13_0++;
            }
        } else {
            v12_2 = 0;
        }
        int v1_16;
        if (p37.readInt() != 0) {
            v1_16 = com.yunke.api.live.model.PasterPlayMode.CREATOR.createFromParcel(p37);
        } else {
            v1_16 = 0;
        }
        int v14_3;
        int v1_17 = ((com.yunke.api.live.model.PasterPlayMode) v1_16);
        String v13_1 = p37.readString();
        if (p37.readInt() == 0) {
            v14_3 = 0;
        } else {
            v14_3 = 1;
        }
        int v19_2;
        int v18_1;
        com.yunke.api.live.model.LivePlatform v15_1 = com.yunke.api.live.model.LivePlatform.valueOf(p37.readString());
        String v16_2 = p37.readString();
        String v17_1 = p37.readString();
        int v19_1 = com.yunke.api.live.model.LiveType.valueOf(p37.readString());
        if (p37.readInt() == 0) {
            v18_1 = v19_1;
            v19_2 = 0;
        } else {
            v19_2 = 1;
            v18_1 = v19_1;
        }
        com.yunke.api.live.model.TaskInfo v2_17;
        if (p37.readInt() != 0) {
            v2_17 = com.yunke.api.live.model.RenderFormat.CREATOR.createFromParcel(p37);
        } else {
            v2_17 = 0;
        }
        com.yunke.api.live.model.TaskInfo v2_20;
        com.yunke.api.live.model.RenderFormat v20_3 = ((com.yunke.api.live.model.RenderFormat) v2_17);
        if (p37.readInt() != 0) {
            v2_20 = com.yunke.api.live.model.LiveVideoLayerConfig.CREATOR.createFromParcel(p37);
        } else {
            v2_20 = 0;
        }
        com.yunke.api.live.model.TaskInfo v2_0;
        com.yunke.api.live.model.LiveVideoLayerConfig v21_1 = ((com.yunke.api.live.model.LiveVideoLayerConfig) v2_20);
        if (p37.readInt() != 0) {
            v2_0 = com.yunke.api.live.model.LiveActionLayerConfig.CREATOR.createFromParcel(p37);
        } else {
            v2_0 = 0;
        }
        com.yunke.api.live.model.TaskInfo v2_3;
        com.yunke.api.live.model.LiveActionLayerConfig v22_1 = ((com.yunke.api.live.model.LiveActionLayerConfig) v2_0);
        if (p37.readInt() != 0) {
            v2_3 = com.yunke.api.live.model.LiveMixLayerConfig.CREATOR.createFromParcel(p37);
        } else {
            v2_3 = 0;
        }
        com.yunke.api.live.model.TaskInfo v2_6;
        com.yunke.api.live.model.LiveMixLayerConfig v23_1 = ((com.yunke.api.live.model.LiveMixLayerConfig) v2_3);
        if (p37.readInt() != 0) {
            v2_6 = com.yunke.api.live.model.LiveGreenLayerConfig.CREATOR.createFromParcel(p37);
        } else {
            v2_6 = 0;
        }
        java.util.HashMap v29_0;
        java.util.ArrayList v11_1;
        com.yunke.api.live.model.LiveGreenLayerConfig v24_1 = ((com.yunke.api.live.model.LiveGreenLayerConfig) v2_6);
        com.yunke.api.live.model.DurationUseType v25 = com.yunke.api.live.model.DurationUseType.valueOf(p37.readString());
        com.yunke.api.live.model.AudioSourceType v26 = com.yunke.api.live.model.AudioSourceType.valueOf(p37.readString());
        com.yunke.api.live.model.RatioType v27 = com.yunke.api.live.model.RatioType.valueOf(p37.readString());
        if (p37.readInt() != 0) {
            com.yunke.api.live.model.TaskInfo v2_11 = p37.readInt();
            v11_1 = new java.util.ArrayList(v2_11);
            v29_0 = v1_17;
            int v1_2 = 0;
            while (v1_2 != v2_11) {
                int v30_0 = v1_2;
                v11_1.add(com.yunke.api.live.model.LayerConfigScene.CREATOR.createFromParcel(p37));
                v1_2 = (v30_0 + 1);
            }
        } else {
            v29_0 = v1_17;
            v11_1 = 0;
        }
        int v30_1;
        com.yunke.api.live.model.TaskInfo v2_13;
        if (p37.readInt() != 0) {
            int v1_6 = p37.readInt();
            v2_13 = new java.util.HashMap(v1_6);
            v30_1 = v3_4;
            int v3_0 = 0;
            while (v3_0 != v1_6) {
                String v4 = p37.readString();
                this = v1_6;
                int v1_7 = p37.readInt();
                int v32 = v3_0;
                int v3_2 = new java.util.ArrayList(v1_7);
                String v33_0 = v5_1;
                String v5_0 = 0;
                while (v5_0 != v1_7) {
                    int v34 = v1_7;
                    v3_2.add(com.yunke.api.live.model.LayerConfigScene.CREATOR.createFromParcel(p37));
                    v5_0++;
                    v1_7 = v34;
                }
                v2_13.put(v4, v3_2);
                v3_0 = (v32 + 1);
                v1_6 = this;
                v5_1 = v33_0;
            }
        } else {
            v30_1 = v3_4;
            v2_13 = 0;
        }
        return new com.yunke.api.live.model.TaskInfo(v30_1, v5_1, v6, v7, v9, v10, v12_2, v29_0, v13_1, v14_3, v15_1, v16_2, v17_1, v18_1, v19_2, v20_3, v21_1, v22_1, v23_1, v24_1, v25, v26, v27, v11_1, v2_13);
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.live.model.TaskInfo[] newArray(int p1)
    {
        this = new com.yunke.api.live.model.TaskInfo[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
