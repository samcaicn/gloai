package com.yunke.api.studio.model;
public final class BGMusicComponent$Creator implements android.os.Parcelable$Creator {

    public BGMusicComponent$Creator()
    {
        return;
    }

    public final com.yunke.api.studio.model.BGMusicComponent createFromParcel(android.os.Parcel p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "parcel");
        String v1 = p7.readString();
        String v2 = p7.readString();
        int v6_2 = p7.readInt();
        java.util.ArrayList v3_1 = new java.util.ArrayList(v6_2);
        com.yunke.api.studio.model.BGMusicComponent v0_0 = 0;
        int v4_0 = 0;
        while (v4_0 != v6_2) {
            v3_1.add(com.yunke.api.live.model.AudioInfo.CREATOR.createFromParcel(p7));
            v4_0++;
        }
        if (p7.readInt() != 0) {
            v0_0 = 1;
        }
        return new com.yunke.api.studio.model.BGMusicComponent(v1, v2, v3_1, v0_0, p7.readFloat());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.studio.model.BGMusicComponent[] newArray(int p1)
    {
        this = new com.yunke.api.studio.model.BGMusicComponent[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
