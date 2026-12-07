package com.yunke.home.model.vo;
public final class ChoosePasterGroupVO {
    private boolean isChoose;
    private final String name;
    private int order;
    private final java.util.List pasterSceneList;

    public ChoosePasterGroupVO(boolean p2, String p3, java.util.List p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "pasterSceneList");
        this.isChoose = p2;
        this.name = p3;
        this.pasterSceneList = p4;
        this.order = p5;
        return;
    }

    public synthetic ChoosePasterGroupVO(boolean p2, String p3, java.util.List p4, int p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.home.model.vo.ChoosePasterGroupVO copy$default(com.yunke.home.model.vo.ChoosePasterGroupVO p0, boolean p1, String p2, java.util.List p3, int p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.isChoose;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.pasterSceneList;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.order;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final boolean component1()
    {
        return this.isChoose;
    }

    public final String component2()
    {
        return this.name;
    }

    public final java.util.List component3()
    {
        return this.pasterSceneList;
    }

    public final int component4()
    {
        return this.order;
    }

    public final com.yunke.home.model.vo.ChoosePasterGroupVO copy(boolean p1, String p2, java.util.List p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "pasterSceneList");
        com.yunke.home.model.vo.ChoosePasterGroupVO v0_2 = new com.yunke.home.model.vo.ChoosePasterGroupVO;
        v0_2(p1, p2, p3, p4);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.ChoosePasterGroupVO)) {
                if (this.isChoose == ((com.yunke.home.model.vo.ChoosePasterGroupVO) p5).isChoose) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.vo.ChoosePasterGroupVO) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.pasterSceneList, ((com.yunke.home.model.vo.ChoosePasterGroupVO) p5).pasterSceneList)) {
                            if (this.order == ((com.yunke.home.model.vo.ChoosePasterGroupVO) p5).order) {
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
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getName()
    {
        return this.name;
    }

    public final int getOrder()
    {
        return this.order;
    }

    public final java.util.List getPasterSceneList()
    {
        return this.pasterSceneList;
    }

    public int hashCode()
    {
        return ((((((Boolean.hashCode(this.isChoose) * 31) + this.name.hashCode()) * 31) + this.pasterSceneList.hashCode()) * 31) + Integer.hashCode(this.order));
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
        String v1 = this.name;
        java.util.List v2 = this.pasterSceneList;
        String v5_3 = this.order;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("ChoosePasterGroupVO(isChoose=");
        v3_1.append(v0_0);
        v3_1.append(", name=");
        v3_1.append(v1);
        v3_1.append(", pasterSceneList=");
        v3_1.append(v2);
        v3_1.append(", order=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
