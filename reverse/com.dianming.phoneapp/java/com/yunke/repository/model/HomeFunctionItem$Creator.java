package com.yunke.repository.model;
public final class HomeFunctionItem$Creator implements android.os.Parcelable$Creator {

    public HomeFunctionItem$Creator()
    {
        return;
    }

    public final com.yunke.repository.model.HomeFunctionItem createFromParcel(android.os.Parcel p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "parcel");
        int v0_3 = p14.readInt();
        java.util.ArrayList v2_1 = new java.util.ArrayList(v0_3);
        String v3_1 = 0;
        while (v3_1 != v0_3) {
            v2_1.add(com.yunke.repository.model.TabItem.CREATOR.createFromParcel(p14));
            v3_1++;
        }
        int v0_2;
        String v3_0 = p14.readString();
        int v4_0 = p14.readInt();
        int v5 = p14.readInt();
        String v6 = p14.readString();
        String v7 = p14.readString();
        int v8 = 1;
        if (p14.readInt() == 0) {
            v0_2 = 1;
            v8 = 0;
        } else {
            v0_2 = 1;
        }
        int v9_1;
        if (p14.readInt() == 0) {
            v9_1 = 0;
        } else {
            v9_1 = v0_2;
        }
        int v11_1;
        int v10 = p14.readInt();
        if (p14.readInt() == 0) {
            v11_1 = 0;
        } else {
            v11_1 = v0_2;
        }
        return new com.yunke.repository.model.HomeFunctionItem(v2_1, v3_0, v4_0, v5, v6, v7, v8, v9_1, v10, v11_1, p14.readString());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.repository.model.HomeFunctionItem[] newArray(int p1)
    {
        com.yunke.repository.model.HomeFunctionItem[] v1_1 = new com.yunke.repository.model.HomeFunctionItem[p1];
        return v1_1;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
