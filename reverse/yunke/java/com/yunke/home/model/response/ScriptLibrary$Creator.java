package com.yunke.home.model.response;
public final class ScriptLibrary$Creator implements android.os.Parcelable$Creator {

    public ScriptLibrary$Creator()
    {
        return;
    }

    public final com.yunke.home.model.response.ScriptLibrary createFromParcel(android.os.Parcel p11)
    {
        Integer v10_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "parcel");
        long v1 = p11.readLong();
        String v3 = p11.readString();
        Integer v4_0 = 0;
        if (p11.readInt() != 0) {
            v10_2 = Integer.valueOf(p11.readInt());
        } else {
            v10_2 = 0;
        }
        String v5 = p11.readString();
        String v6 = p11.readString();
        if (p11.readInt() != 0) {
            v4_0 = Long.valueOf(p11.readLong());
        }
        return new com.yunke.home.model.response.ScriptLibrary(v1, v3, v10_2, v5, v6, v4_0, p11.readString(), p11.readString());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.response.ScriptLibrary[] newArray(int p1)
    {
        this = new com.yunke.home.model.response.ScriptLibrary[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
