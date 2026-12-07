package com.yunke.home.model.db.table;
public final class InteractionMaterialGroupEntity$Creator implements android.os.Parcelable$Creator {

    public InteractionMaterialGroupEntity$Creator()
    {
        return;
    }

    public final com.yunke.home.model.db.table.InteractionMaterialGroupEntity createFromParcel(android.os.Parcel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "parcel");
        com.yunke.home.model.db.table.InteractionMaterialGroupEntity v3_1 = new com.yunke.home.model.db.table.InteractionMaterialGroupEntity;
        v3_1(p4.readInt(), p4.readString(), ((java.util.Date) p4.readSerializable()), ((java.util.Date) p4.readSerializable()));
        return v3_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.db.table.InteractionMaterialGroupEntity[] newArray(int p1)
    {
        this = new com.yunke.home.model.db.table.InteractionMaterialGroupEntity[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
