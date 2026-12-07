package com.yunke.home.model.vo;
public final class ChoosePasterLayerConfigVO$Creator implements android.os.Parcelable$Creator {

    public ChoosePasterLayerConfigVO$Creator()
    {
        return;
    }

    public final com.yunke.home.model.vo.ChoosePasterLayerConfigVO createFromParcel(android.os.Parcel p2)
    {
        int v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parcel");
        com.yunke.home.model.vo.ChoosePasterLayerConfigVO v1_1 = new com.yunke.home.model.vo.ChoosePasterLayerConfigVO;
        if (p2.readInt() == 0) {
            v2_1 = 0;
        } else {
            v2_1 = 1;
        }
        v1_1(((com.yunke.home.model.db.table.PasterLayerConfigEntity) com.yunke.home.model.db.table.PasterLayerConfigEntity.CREATOR.createFromParcel(p2)), v2_1);
        return v1_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.vo.ChoosePasterLayerConfigVO[] newArray(int p1)
    {
        this = new com.yunke.home.model.vo.ChoosePasterLayerConfigVO[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
