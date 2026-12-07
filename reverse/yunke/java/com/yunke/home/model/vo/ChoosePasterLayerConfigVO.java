package com.yunke.home.model.vo;
public final class ChoosePasterLayerConfigVO implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private boolean isChoose;
    private final com.yunke.home.model.db.table.PasterLayerConfigEntity pasterLayerConfig;

    static ChoosePasterLayerConfigVO()
    {
        com.yunke.home.model.vo.ChoosePasterLayerConfigVO.CREATOR = new com.yunke.home.model.vo.ChoosePasterLayerConfigVO$Creator();
        return;
    }

    public ChoosePasterLayerConfigVO(com.yunke.home.model.db.table.PasterLayerConfigEntity p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "pasterLayerConfig");
        this.pasterLayerConfig = p2;
        this.isChoose = p3;
        return;
    }

    public synthetic ChoosePasterLayerConfigVO(com.yunke.home.model.db.table.PasterLayerConfigEntity p1, boolean p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.home.model.vo.ChoosePasterLayerConfigVO copy$default(com.yunke.home.model.vo.ChoosePasterLayerConfigVO p0, com.yunke.home.model.db.table.PasterLayerConfigEntity p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.pasterLayerConfig;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.isChoose;
        }
        return p0.copy(p1, p2);
    }

    public final com.yunke.home.model.db.table.PasterLayerConfigEntity component1()
    {
        return this.pasterLayerConfig;
    }

    public final boolean component2()
    {
        return this.isChoose;
    }

    public final com.yunke.home.model.vo.ChoosePasterLayerConfigVO copy(com.yunke.home.model.db.table.PasterLayerConfigEntity p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "pasterLayerConfig");
        com.yunke.home.model.vo.ChoosePasterLayerConfigVO v0_1 = new com.yunke.home.model.vo.ChoosePasterLayerConfigVO;
        v0_1(p1, p2);
        return v0_1;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.ChoosePasterLayerConfigVO)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.pasterLayerConfig, ((com.yunke.home.model.vo.ChoosePasterLayerConfigVO) p5).pasterLayerConfig)) {
                    if (this.isChoose == ((com.yunke.home.model.vo.ChoosePasterLayerConfigVO) p5).isChoose) {
                        return 1;
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final com.yunke.home.model.db.table.PasterLayerConfigEntity getPasterLayerConfig()
    {
        return this.pasterLayerConfig;
    }

    public int hashCode()
    {
        return ((this.pasterLayerConfig.hashCode() * 31) + Boolean.hashCode(this.isChoose));
    }

    public final boolean isChoose()
    {
        return this.isChoose;
    }

    public final void setChoose(boolean p1)
    {
        this.isChoose = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.pasterLayerConfig;
        String v3_1 = this.isChoose;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("ChoosePasterLayerConfigVO(pasterLayerConfig=");
        v1_1.append(v0_0);
        v1_1.append(", isChoose=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }

    public void writeToParcel(android.os.Parcel p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "out");
        this.pasterLayerConfig.writeToParcel(p2, p3);
        p2.writeInt(this.isChoose);
        return;
    }
}
