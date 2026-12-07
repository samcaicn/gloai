package com.yunke.home.model;
public final class ScriptItem$Creator implements android.os.Parcelable$Creator {

    public ScriptItem$Creator()
    {
        return;
    }

    public final com.yunke.home.model.ScriptItem createFromParcel(android.os.Parcel p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "parcel");
        return new com.yunke.home.model.ScriptItem(p9.readLong(), p9.readLong(), p9.readLong(), p9.readString());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.ScriptItem[] newArray(int p1)
    {
        this = new com.yunke.home.model.ScriptItem[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
