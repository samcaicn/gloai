package com.yunke.api.rpa.model;
public final class KeywordRule$Creator implements android.os.Parcelable$Creator {

    public KeywordRule$Creator()
    {
        return;
    }

    public final com.yunke.api.rpa.model.KeywordRule createFromParcel(android.os.Parcel p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "parcel");
        int v6_1 = p7.readInt();
        String v0 = p7.readString();
        String v1 = p7.readString();
        int v2 = p7.readInt();
        java.util.ArrayList v3_1 = new java.util.ArrayList(v2);
        int v4 = 0;
        while (v4 != v2) {
            v3_1.add(com.yunke.api.live.model.InteractionActionDetail.CREATOR.createFromParcel(p7));
            v4++;
        }
        return new com.yunke.api.rpa.model.KeywordRule(v6_1, v0, v1, v3_1);
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.rpa.model.KeywordRule[] newArray(int p1)
    {
        this = new com.yunke.api.rpa.model.KeywordRule[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
