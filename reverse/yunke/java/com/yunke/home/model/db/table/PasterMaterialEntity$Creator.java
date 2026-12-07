package com.yunke.home.model.db.table;
public final class PasterMaterialEntity$Creator implements android.os.Parcelable$Creator {

    public PasterMaterialEntity$Creator()
    {
        return;
    }

    public final com.yunke.home.model.db.table.PasterMaterialEntity createFromParcel(android.os.Parcel p23)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "parcel");
        return new com.yunke.home.model.db.table.PasterMaterialEntity(p23.readLong(), p23.readLong(), p23.readString(), p23.readString(), p23.readString(), p23.readString(), p23.readString(), p23.readString(), p23.readString(), p23.readString(), p23.readString(), p23.readString(), ((java.util.Date) p23.readSerializable()), ((java.util.Date) p23.readSerializable()), p23.readInt(), p23.readString(), p23.readInt(), p23.readInt());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.db.table.PasterMaterialEntity[] newArray(int p1)
    {
        this = new com.yunke.home.model.db.table.PasterMaterialEntity[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
