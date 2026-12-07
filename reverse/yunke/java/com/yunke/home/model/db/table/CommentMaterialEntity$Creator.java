package com.yunke.home.model.db.table;
public final class CommentMaterialEntity$Creator implements android.os.Parcelable$Creator {

    public CommentMaterialEntity$Creator()
    {
        return;
    }

    public final com.yunke.home.model.db.table.CommentMaterialEntity createFromParcel(android.os.Parcel p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "parcel");
        return new com.yunke.home.model.db.table.CommentMaterialEntity(p13.readInt(), p13.readString(), p13.readString(), p13.readString(), p13.readString(), p13.readLong(), p13.readLong(), ((java.util.Date) p13.readSerializable()), ((java.util.Date) p13.readSerializable()));
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.db.table.CommentMaterialEntity[] newArray(int p1)
    {
        this = new com.yunke.home.model.db.table.CommentMaterialEntity[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
