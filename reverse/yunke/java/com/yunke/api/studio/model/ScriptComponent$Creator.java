package com.yunke.api.studio.model;
public final class ScriptComponent$Creator implements android.os.Parcelable$Creator {

    public ScriptComponent$Creator()
    {
        return;
    }

    public final com.yunke.api.studio.model.ScriptComponent createFromParcel(android.os.Parcel p20)
    {
        int v0_2;
        int v11_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "parcel");
        String v2 = p20.readString();
        String v3 = p20.readString();
        String v4 = p20.readString();
        String v5 = p20.readString();
        String v6 = p20.readString();
        String v7 = p20.readString();
        String v8 = p20.readString();
        int v9 = 0;
        if (p20.readInt() == 0) {
            v0_2 = 0;
            v11_0 = 1;
        } else {
            v0_2 = 0;
            v9 = 1;
            v11_0 = 1;
        }
        int v17_1;
        int v10_1 = p20.readInt();
        long v12_0 = v11_0;
        int v11_1 = p20.readInt();
        long v14_0 = v12_0;
        long v12_1 = p20.readLong();
        int v16 = v14_0;
        long v14_1 = p20.readLong();
        if (p20.readInt() == 0) {
            v17_1 = v16;
            v16 = v0_2;
        } else {
            v17_1 = v16;
        }
        if (p20.readInt() == 0) {
            v17_1 = v0_2;
        }
        return new com.yunke.api.studio.model.ScriptComponent(v2, v3, v4, v5, v6, v7, v8, v9, v10_1, v11_1, v12_1, v14_1, v16, v17_1);
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.studio.model.ScriptComponent[] newArray(int p1)
    {
        this = new com.yunke.api.studio.model.ScriptComponent[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
