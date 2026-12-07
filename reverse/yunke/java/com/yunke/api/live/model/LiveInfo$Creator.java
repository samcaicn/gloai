package com.yunke.api.live.model;
public final class LiveInfo$Creator implements android.os.Parcelable$Creator {

    public LiveInfo$Creator()
    {
        return;
    }

    public final com.yunke.api.live.model.LiveInfo createFromParcel(android.os.Parcel p28)
    {
        int v1_6;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "parcel");
        com.yunke.api.live.model.TaskInfo v3_2 = ((com.yunke.api.live.model.TaskInfo) com.yunke.api.live.model.TaskInfo.CREATOR.createFromParcel(p28));
        String v4 = p28.readString();
        String v5 = p28.readString();
        String v6 = p28.readString();
        com.yunke.api.live.model.LiveInfo v2_0 = 0;
        if (p28.readInt() != 0) {
            v1_6 = com.yunke.api.rpa.model.InteractionNewRule.CREATOR.createFromParcel(p28);
        } else {
            v1_6 = 0;
        }
        int v1_9;
        com.yunke.api.rpa.model.InteractionNewRule v7_1 = ((com.yunke.api.rpa.model.InteractionNewRule) v1_6);
        if (p28.readInt() != 0) {
            v1_9 = com.yunke.api.rpa.model.ShopCarRule.CREATOR.createFromParcel(p28);
        } else {
            v1_9 = 0;
        }
        Integer v9;
        com.yunke.api.rpa.model.ShopCarRule v8_1 = ((com.yunke.api.rpa.model.ShopCarRule) v1_9);
        if (p28.readInt() != 0) {
            v9 = Integer.valueOf(p28.readInt());
        } else {
            v9 = 0;
        }
        int v10 = p28.readInt();
        int v11 = p28.readInt();
        int v12 = p28.readInt();
        if (p28.readInt() != 0) {
            v2_0 = Integer.valueOf(p28.readInt());
        }
        int v13 = v2_0;
        String v14 = p28.readString();
        String v15 = p28.readString();
        int v16 = p28.readInt();
        String v17 = p28.readString();
        String v18 = p28.readString();
        String v19 = p28.readString();
        String v20 = p28.readString();
        com.yunke.api.live.model.RoomType v21 = com.yunke.api.live.model.RoomType.valueOf(p28.readString());
        int v1_3 = p28.readInt();
        com.yunke.api.live.model.LiveInfo v2_2 = new java.util.ArrayList(v1_3);
        java.util.ArrayList v22_0 = 0;
        this = v3_2;
        com.yunke.api.live.model.TaskInfo v3_0 = 0;
        while (v3_0 != v1_3) {
            String v24_1 = v1_3;
            v2_2.add(p28.readParcelable(com.yunke.api.live.model.LiveInfo.getClassLoader()));
            v3_0++;
            v1_3 = v24_1;
        }
        String v23_0 = p28.readString();
        String v24_0 = p28.readString();
        String v25 = p28.readString();
        if (p28.readInt() != 0) {
            v22_0 = 1;
        }
        return new com.yunke.api.live.model.LiveInfo(this, v4, v5, v6, v7_1, v8_1, v9, v10, v11, v12, v13, v14, v15, v16, v17, v18, v19, v20, v21, v2_2, v23_0, v24_0, v25, v22_0);
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.live.model.LiveInfo[] newArray(int p1)
    {
        this = new com.yunke.api.live.model.LiveInfo[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
