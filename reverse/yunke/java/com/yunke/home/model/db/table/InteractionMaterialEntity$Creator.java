package com.yunke.home.model.db.table;
public final class InteractionMaterialEntity$Creator implements android.os.Parcelable$Creator {

    public InteractionMaterialEntity$Creator()
    {
        return;
    }

    public final com.yunke.home.model.db.table.InteractionMaterialEntity createFromParcel(android.os.Parcel p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "parcel");
        return new com.yunke.home.model.db.table.InteractionMaterialEntity(p13.readLong(), p13.readInt(), p13.readInt(), p13.readString(), ((java.util.Date) p13.readSerializable()), ((java.util.Date) p13.readSerializable()), p13.readString(), p13.readInt(), p13.readString(), p13.readInt());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.db.table.InteractionMaterialEntity[] newArray(int p1)
    {
        this = new com.yunke.home.model.db.table.InteractionMaterialEntity[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
