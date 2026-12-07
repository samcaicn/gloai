package com.yunke.api.live.model;
public final class InteractionAction$Creator implements android.os.Parcelable$Creator {

    public InteractionAction$Creator()
    {
        return;
    }

    public final com.yunke.api.live.model.InteractionAction createFromParcel(android.os.Parcel p12)
    {
        java.util.ArrayList v7_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "parcel");
        String v1 = p12.readString();
        String v2 = p12.readString();
        String v3 = p12.readString();
        String v4 = p12.readString();
        String v5 = p12.readString();
        int v0_0 = 0;
        java.util.ArrayList v6_0 = 0;
        if (p12.readInt() != 0) {
            int v11_2 = p12.readInt();
            v7_1 = new java.util.ArrayList(v11_2);
            Object v8_0 = 0;
            while (v8_0 != v11_2) {
                v7_1.add(com.yunke.api.live.model.InteractionReplyDetail.CREATOR.createFromParcel(p12));
                v8_0++;
            }
        } else {
            v7_1 = 0;
        }
        if (p12.readInt() != 0) {
            int v11_4 = p12.readInt();
            v6_0 = new java.util.ArrayList(v11_4);
            while (v0_0 != v11_4) {
                v6_0.add(com.yunke.api.live.model.InteractionReplyDetail.CREATOR.createFromParcel(p12));
                v0_0++;
            }
        }
        return new com.yunke.api.live.model.InteractionAction(v1, v2, v3, v4, v5, v7_1, v6_0, p12.readString());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.live.model.InteractionAction[] newArray(int p1)
    {
        this = new com.yunke.api.live.model.InteractionAction[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
