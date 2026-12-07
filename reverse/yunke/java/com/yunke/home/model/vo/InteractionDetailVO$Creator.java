package com.yunke.home.model.vo;
public final class InteractionDetailVO$Creator implements android.os.Parcelable$Creator {

    public InteractionDetailVO$Creator()
    {
        return;
    }

    public final com.yunke.home.model.vo.InteractionDetailVO createFromParcel(android.os.Parcel p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "parcel");
        String v5_1 = p6.readString();
        com.yunke.home.model.db.table.InteractionMaterialEntity v0_2 = ((com.yunke.home.model.db.table.InteractionMaterialEntity) com.yunke.home.model.db.table.InteractionMaterialEntity.CREATOR.createFromParcel(p6));
        int v1 = p6.readInt();
        java.util.ArrayList v2_1 = new java.util.ArrayList(v1);
        int v3 = 0;
        while (v3 != v1) {
            v2_1.add(com.yunke.home.model.db.table.InteractionMaterialVoiceEntity.CREATOR.createFromParcel(p6));
            v3++;
        }
        return new com.yunke.home.model.vo.InteractionDetailVO(v5_1, v0_2, v2_1);
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.vo.InteractionDetailVO[] newArray(int p1)
    {
        this = new com.yunke.home.model.vo.InteractionDetailVO[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
