package com.yunke.home.model.vo;
public final class ChoosePasterLibraryVO {
    private final com.yunke.api.live.model.SceneConfig data;
    private boolean isChoose;
    private int order;

    public ChoosePasterLibraryVO(boolean p2, com.yunke.api.live.model.SceneConfig p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "data");
        this.isChoose = p2;
        this.data = p3;
        this.order = p4;
        return;
    }

    public synthetic ChoosePasterLibraryVO(boolean p2, com.yunke.api.live.model.SceneConfig p3, int p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.home.model.vo.ChoosePasterLibraryVO copy$default(com.yunke.home.model.vo.ChoosePasterLibraryVO p0, boolean p1, com.yunke.api.live.model.SceneConfig p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.isChoose;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.data;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.order;
        }
        return p0.copy(p1, p2, p3);
    }

    public final boolean component1()
    {
        return this.isChoose;
    }

    public final com.yunke.api.live.model.SceneConfig component2()
    {
        return this.data;
    }

    public final int component3()
    {
        return this.order;
    }

    public final com.yunke.home.model.vo.ChoosePasterLibraryVO copy(boolean p1, com.yunke.api.live.model.SceneConfig p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        com.yunke.home.model.vo.ChoosePasterLibraryVO v0_1 = new com.yunke.home.model.vo.ChoosePasterLibraryVO;
        v0_1(p1, p2, p3);
        return v0_1;
    }

    public boolean equals(Object p3)
    {
        if (this != p3) {
            String v0_0;
            if (p3 == null) {
                v0_0 = 0;
            } else {
                v0_0 = p3.getClass();
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.home.model.vo.ChoosePasterLibraryVO, v0_0)) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(p3, "null cannot be cast to non-null type com.yunke.home.model.vo.ChoosePasterLibraryVO");
                return kotlin.jvm.internal.Intrinsics.areEqual(this.data.getId(), ((com.yunke.home.model.vo.ChoosePasterLibraryVO) p3).data.getId());
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final com.yunke.api.live.model.SceneConfig getData()
    {
        return this.data;
    }

    public final int getOrder()
    {
        return this.order;
    }

    public int hashCode()
    {
        return this.data.getId().hashCode();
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

    public final void setOrder(int p1)
    {
        this.order = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.isChoose;
        com.yunke.api.live.model.SceneConfig v1 = this.data;
        String v4_3 = this.order;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("ChoosePasterLibraryVO(isChoose=");
        v2_1.append(v0_0);
        v2_1.append(", data=");
        v2_1.append(v1);
        v2_1.append(", order=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
