package com.yunke.home.model.db.table;
public final class PasterMaterialGroupEntity$Creator implements android.os.Parcelable$Creator {

    public PasterMaterialGroupEntity$Creator()
    {
        return;
    }

    public final com.yunke.home.model.db.table.PasterMaterialGroupEntity createFromParcel(android.os.Parcel p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "parcel");
        return new com.yunke.home.model.db.table.PasterMaterialGroupEntity(p9.readLong(), p9.readString(), ((java.util.Date) p9.readSerializable()), ((java.util.Date) p9.readSerializable()), p9.readInt(), p9.readInt());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.db.table.PasterMaterialGroupEntity[] newArray(int p1)
    {
        this = new com.yunke.home.model.db.table.PasterMaterialGroupEntity[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
