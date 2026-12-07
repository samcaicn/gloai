package com.yunke.home.model.db.table;
public final class PasterLayerConfigEntity$Creator implements android.os.Parcelable$Creator {

    public PasterLayerConfigEntity$Creator()
    {
        return;
    }

    public final com.yunke.home.model.db.table.PasterLayerConfigEntity createFromParcel(android.os.Parcel p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "parcel");
        return new com.yunke.home.model.db.table.PasterLayerConfigEntity(p15.readLong(), p15.readString(), p15.readLong(), p15.readString(), p15.readInt(), p15.readInt(), p15.readInt(), p15.readInt(), p15.readString(), ((java.util.Date) p15.readSerializable()), ((java.util.Date) p15.readSerializable()));
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.db.table.PasterLayerConfigEntity[] newArray(int p1)
    {
        this = new com.yunke.home.model.db.table.PasterLayerConfigEntity[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
