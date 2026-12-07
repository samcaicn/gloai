package com.yunke.api.home.model;
public final class InteractionRequest$Creator implements android.os.Parcelable$Creator {

    public InteractionRequest$Creator()
    {
        return;
    }

    public final com.yunke.api.home.model.InteractionRequest createFromParcel(android.os.Parcel p11)
    {
        com.yunke.api.home.model.InteractionRequest v8_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "parcel");
        String v1 = p11.readString();
        String v2 = p11.readString();
        int v3 = p11.readInt();
        int v4 = p11.readInt();
        int v5 = p11.readInt();
        String v6 = p11.readString();
        int v7 = p11.readInt();
        if (p11.readInt() != 0) {
            int v10_2 = p11.readInt();
            com.yunke.api.home.model.InteractionRequest v0_1 = new java.util.ArrayList(v10_2);
            com.yunke.api.home.model.InteractionRequest v8_0 = 0;
            while (v8_0 != v10_2) {
                v0_1.add(com.yunke.api.home.model.InteractionId.CREATOR.createFromParcel(p11));
                v8_0++;
            }
            v8_1 = v0_1;
        } else {
            v8_1 = 0;
        }
        return new com.yunke.api.home.model.InteractionRequest(v1, v2, v3, v4, v5, v6, v7, v8_1);
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.home.model.InteractionRequest[] newArray(int p1)
    {
        this = new com.yunke.api.home.model.InteractionRequest[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
