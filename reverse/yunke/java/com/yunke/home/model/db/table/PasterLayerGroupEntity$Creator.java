package com.yunke.home.model.db.table;
public final class PasterLayerGroupEntity$Creator implements android.os.Parcelable$Creator {

    public PasterLayerGroupEntity$Creator()
    {
        return;
    }

    public final com.yunke.home.model.db.table.PasterLayerGroupEntity createFromParcel(android.os.Parcel p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "parcel");
        return new com.yunke.home.model.db.table.PasterLayerGroupEntity(p7.readLong(), p7.readString(), ((java.util.Date) p7.readSerializable()), ((java.util.Date) p7.readSerializable()));
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.db.table.PasterLayerGroupEntity[] newArray(int p1)
    {
        this = new com.yunke.home.model.db.table.PasterLayerGroupEntity[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
