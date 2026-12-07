package com.yunke.api.rpa.model;
public final class ReplyDetail$Creator implements android.os.Parcelable$Creator {

    public ReplyDetail$Creator()
    {
        return;
    }

    public final com.yunke.api.rpa.model.ReplyDetail createFromParcel(android.os.Parcel p6)
    {
        java.util.ArrayList v2_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "parcel");
        int v0 = 0;
        java.util.ArrayList v1_1 = 0;
        if (p6.readInt() != 0) {
            com.yunke.api.rpa.model.ReplyDetail v5_5 = p6.readInt();
            v2_0 = new java.util.ArrayList(v5_5);
            Object v3_0 = 0;
            while (v3_0 != v5_5) {
                v2_0.add(com.yunke.api.live.model.InteractionReplyDetail.CREATOR.createFromParcel(p6));
                v3_0++;
            }
        } else {
            v2_0 = 0;
        }
        if (p6.readInt() != 0) {
            com.yunke.api.rpa.model.ReplyDetail v5_2 = p6.readInt();
            v1_1 = new java.util.ArrayList(v5_2);
            while (v0 != v5_2) {
                v1_1.add(com.yunke.api.live.model.InteractionReplyDetail.CREATOR.createFromParcel(p6));
                v0++;
            }
        }
        com.yunke.api.rpa.model.ReplyDetail v5_4 = new com.yunke.api.rpa.model.ReplyDetail;
        v5_4(v2_0, v1_1);
        return v5_4;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.rpa.model.ReplyDetail[] newArray(int p1)
    {
        this = new com.yunke.api.rpa.model.ReplyDetail[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
