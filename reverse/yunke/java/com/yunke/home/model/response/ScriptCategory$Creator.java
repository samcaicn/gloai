package com.yunke.home.model.response;
public final class ScriptCategory$Creator implements android.os.Parcelable$Creator {

    public ScriptCategory$Creator()
    {
        return;
    }

    public final com.yunke.home.model.response.ScriptCategory createFromParcel(android.os.Parcel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "parcel");
        com.yunke.home.model.response.ScriptCategory v2_1 = new com.yunke.home.model.response.ScriptCategory;
        v2_1(p3.readInt(), p3.readString(), p3.readInt());
        return v2_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.response.ScriptCategory[] newArray(int p1)
    {
        this = new com.yunke.home.model.response.ScriptCategory[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
