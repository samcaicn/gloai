package com.yunke.home.model.response;
public final class LiveTask$Creator implements android.os.Parcelable$Creator {

    public LiveTask$Creator()
    {
        return;
    }

    public final com.yunke.home.model.response.LiveTask createFromParcel(android.os.Parcel p22)
    {
        String v2_1;
        int v17_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "parcel");
        String v3_1 = p22.readString();
        int v4 = p22.readInt();
        String v5 = p22.readString();
        String v6 = p22.readString();
        String v7 = p22.readString();
        String v8 = p22.readString();
        double v9 = p22.readDouble();
        int v11 = p22.readInt();
        int v12 = p22.readInt();
        long v13 = p22.readLong();
        String v15 = p22.readString();
        int v16_0 = 0;
        if (p22.readInt() != 0) {
            int v1_2 = p22.readInt();
            v2_1 = new java.util.ArrayList(v1_2);
            v17_0 = v3_1;
            String v3_0 = 0;
            while (v3_0 != v1_2) {
                int v18_0 = v1_2;
                v2_1.add(com.yunke.home.model.response.VideoLibrary.CREATOR.createFromParcel(p22));
                v3_0++;
                v1_2 = v18_0;
            }
        } else {
            v17_0 = v3_1;
            v2_1 = 0;
        }
        String v2_3;
        if (p22.readInt() != 0) {
            int v1_6 = p22.readInt();
            String v3_3 = new java.util.ArrayList(v1_6);
            this = v2_1;
            String v2_2 = 0;
            while (v2_2 != v1_6) {
                int v18_1 = v1_6;
                v3_3.add(com.yunke.home.model.response.AudioLibrary.CREATOR.createFromParcel(p22));
                v2_2++;
                v1_6 = v18_1;
            }
            v2_3 = v3_3;
        } else {
            this = v2_1;
            v2_3 = 0;
        }
        int v18_2 = p22.readString();
        String v19 = p22.readString();
        if (p22.readInt() != 0) {
            v16_0 = 1;
        }
        return new com.yunke.home.model.response.LiveTask(v17_0, v4, v5, v6, v7, v8, v9, v11, v12, v13, v15, this, v2_3, v18_2, v19, v16_0);
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.response.LiveTask[] newArray(int p1)
    {
        this = new com.yunke.home.model.response.LiveTask[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
