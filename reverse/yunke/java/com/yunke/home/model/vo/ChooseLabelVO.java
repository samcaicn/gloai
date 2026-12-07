package com.yunke.home.model.vo;
public final class ChooseLabelVO {
    private boolean chooseAble;
    private boolean isChoose;
    private final String name;
    private boolean showAddItem;

    public ChooseLabelVO(String p2, boolean p3, boolean p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        this.name = p2;
        this.isChoose = p3;
        this.showAddItem = p4;
        this.chooseAble = p5;
        return;
    }

    public synthetic ChooseLabelVO(String p2, boolean p3, boolean p4, boolean p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 1;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.home.model.vo.ChooseLabelVO copy$default(com.yunke.home.model.vo.ChooseLabelVO p0, String p1, boolean p2, boolean p3, boolean p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.isChoose;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.showAddItem;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.chooseAble;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.name;
    }

    public final boolean component2()
    {
        return this.isChoose;
    }

    public final boolean component3()
    {
        return this.showAddItem;
    }

    public final boolean component4()
    {
        return this.chooseAble;
    }

    public final com.yunke.home.model.vo.ChooseLabelVO copy(String p1, boolean p2, boolean p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "name");
        com.yunke.home.model.vo.ChooseLabelVO v0_1 = new com.yunke.home.model.vo.ChooseLabelVO;
        v0_1(p1, p2, p3, p4);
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
            if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.home.model.vo.ChooseLabelVO, v0_0)) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(p3, "null cannot be cast to non-null type com.yunke.home.model.vo.ChooseLabelVO");
                return kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.vo.ChooseLabelVO) p3).name);
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final boolean getChooseAble()
    {
        return this.chooseAble;
    }

    public final String getName()
    {
        return this.name;
    }

    public final boolean getShowAddItem()
    {
        return this.showAddItem;
    }

    public int hashCode()
    {
        return this.name.hashCode();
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

    public final void setChooseAble(boolean p1)
    {
        this.chooseAble = p1;
        return;
    }

    public final void setShowAddItem(boolean p1)
    {
        this.showAddItem = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.name;
        boolean v1 = this.isChoose;
        boolean v2 = this.showAddItem;
        String v5_3 = this.chooseAble;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("ChooseLabelVO(name=");
        v3_1.append(v0_0);
        v3_1.append(", isChoose=");
        v3_1.append(v1);
        v3_1.append(", showAddItem=");
        v3_1.append(v2);
        v3_1.append(", chooseAble=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
