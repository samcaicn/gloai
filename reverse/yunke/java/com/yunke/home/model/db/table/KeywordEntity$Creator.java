package com.yunke.home.model.db.table;
public final class KeywordEntity$Creator implements android.os.Parcelable$Creator {

    public KeywordEntity$Creator()
    {
        return;
    }

    public final com.yunke.home.model.db.table.KeywordEntity createFromParcel(android.os.Parcel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "parcel");
        com.yunke.home.model.db.table.KeywordEntity v2_1 = new com.yunke.home.model.db.table.KeywordEntity;
        v2_1(p3.readInt(), p3.readString(), ((java.util.Date) p3.readSerializable()));
        return v2_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.db.table.KeywordEntity[] newArray(int p1)
    {
        this = new com.yunke.home.model.db.table.KeywordEntity[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
