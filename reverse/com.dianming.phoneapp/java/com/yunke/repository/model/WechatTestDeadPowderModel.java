package com.yunke.repository.model;
public final class WechatTestDeadPowderModel {
    private int endIndex;
    private boolean isAddLab;
    private boolean isDel;
    private boolean isRemark;
    private String labelStr;
    private int mStartIndex;
    private java.util.List sendList;

    public WechatTestDeadPowderModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public WechatTestDeadPowderModel(String p2, int p3, int p4, boolean p5, boolean p6, boolean p7, java.util.List p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "labelStr");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "sendList");
        this.labelStr = p2;
        this.mStartIndex = p3;
        this.endIndex = p4;
        this.isDel = p5;
        this.isAddLab = p6;
        this.isRemark = p7;
        this.sendList = p8;
        return;
    }

    public synthetic WechatTestDeadPowderModel(String p2, int p3, int p4, boolean p5, boolean p6, boolean p7, java.util.List p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 1) != 0) {
            p2 = "";
        }
        if ((p9 & 2) != 0) {
            p3 = 0;
        }
        if ((p9 & 4) != 0) {
            p4 = -1;
        }
        if ((p9 & 8) != 0) {
            p5 = 0;
        }
        if ((p9 & 16) != 0) {
            p6 = 0;
        }
        if ((p9 & 32) != 0) {
            p7 = 0;
        }
        if ((p9 & 64) != 0) {
            p8 = new java.util.ArrayList();
        }
        this(p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public static synthetic com.yunke.repository.model.WechatTestDeadPowderModel copy$default(com.yunke.repository.model.WechatTestDeadPowderModel p0, String p1, int p2, int p3, boolean p4, boolean p5, boolean p6, java.util.List p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.labelStr;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.mStartIndex;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.endIndex;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.isDel;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.isAddLab;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.isRemark;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.sendList;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.labelStr;
    }

    public final int component2()
    {
        return this.mStartIndex;
    }

    public final int component3()
    {
        return this.endIndex;
    }

    public final boolean component4()
    {
        return this.isDel;
    }

    public final boolean component5()
    {
        return this.isAddLab;
    }

    public final boolean component6()
    {
        return this.isRemark;
    }

    public final java.util.List component7()
    {
        return this.sendList;
    }

    public final com.yunke.repository.model.WechatTestDeadPowderModel copy(String p10, int p11, int p12, boolean p13, boolean p14, boolean p15, java.util.List p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "labelStr");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "sendList");
        return new com.yunke.repository.model.WechatTestDeadPowderModel(p10, p11, p12, p13, p14, p15, p16);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.WechatTestDeadPowderModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.labelStr, ((com.yunke.repository.model.WechatTestDeadPowderModel) p5).labelStr)) {
                    if (this.mStartIndex == ((com.yunke.repository.model.WechatTestDeadPowderModel) p5).mStartIndex) {
                        if (this.endIndex == ((com.yunke.repository.model.WechatTestDeadPowderModel) p5).endIndex) {
                            if (this.isDel == ((com.yunke.repository.model.WechatTestDeadPowderModel) p5).isDel) {
                                if (this.isAddLab == ((com.yunke.repository.model.WechatTestDeadPowderModel) p5).isAddLab) {
                                    if (this.isRemark == ((com.yunke.repository.model.WechatTestDeadPowderModel) p5).isRemark) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.sendList, ((com.yunke.repository.model.WechatTestDeadPowderModel) p5).sendList)) {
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

    public final int getEndIndex()
    {
        return this.endIndex;
    }

    public final String getLabelStr()
    {
        return this.labelStr;
    }

    public final int getMStartIndex()
    {
        return this.mStartIndex;
    }

    public final java.util.List getSendList()
    {
        return this.sendList;
    }

    public int hashCode()
    {
        int v0_1 = ((((this.labelStr.hashCode() * 31) + Integer.hashCode(this.mStartIndex)) * 31) + Integer.hashCode(this.endIndex));
        int v1_1 = this.isDel;
        boolean v2 = 1;
        if (v1_1 != 0) {
            v1_1 = 1;
        }
        int v1_2 = this.isAddLab;
        if (v1_2 != 0) {
            v1_2 = 1;
        }
        int v1_3 = this.isRemark;
        if (v1_3 == 0) {
            v2 = v1_3;
        }
        return ((((((((v0_1 * 31) + v1_1) * 31) + v1_2) * 31) + v2) * 31) + this.sendList.hashCode());
    }

    public final boolean isAddLab()
    {
        return this.isAddLab;
    }

    public final boolean isDel()
    {
        return this.isDel;
    }

    public final boolean isRemark()
    {
        return this.isRemark;
    }

    public final void setAddLab(boolean p1)
    {
        this.isAddLab = p1;
        return;
    }

    public final void setDel(boolean p1)
    {
        this.isDel = p1;
        return;
    }

    public final void setEndIndex(int p1)
    {
        this.endIndex = p1;
        return;
    }

    public final void setLabelStr(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.labelStr = p2;
        return;
    }

    public final void setMStartIndex(int p1)
    {
        this.mStartIndex = p1;
        return;
    }

    public final void setRemark(boolean p1)
    {
        this.isRemark = p1;
        return;
    }

    public final void setSendList(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.sendList = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.labelStr;
        int v1 = this.mStartIndex;
        int v2 = this.endIndex;
        boolean v3 = this.isDel;
        boolean v4 = this.isAddLab;
        boolean v5 = this.isRemark;
        java.util.List v6 = this.sendList;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("WechatTestDeadPowderModel(labelStr=");
        v7_1.append(v0_0);
        v7_1.append(", mStartIndex=");
        v7_1.append(v1);
        v7_1.append(", endIndex=");
        v7_1.append(v2);
        v7_1.append(", isDel=");
        v7_1.append(v3);
        v7_1.append(", isAddLab=");
        v7_1.append(v4);
        v7_1.append(", isRemark=");
        v7_1.append(v5);
        v7_1.append(", sendList=");
        v7_1.append(v6);
        v7_1.append(")");
        return v7_1.toString();
    }
}
