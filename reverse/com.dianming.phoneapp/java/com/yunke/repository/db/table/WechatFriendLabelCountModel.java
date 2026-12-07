package com.yunke.repository.db.table;
public final class WechatFriendLabelCountModel {
    private String backgroundColor;
    private java.util.List imageHead;
    private boolean isSelect;
    private Integer itemType;
    private int labelCount;
    private String labelName;
    private Integer labelType;
    private boolean startLabel;

    public WechatFriendLabelCountModel(String p2, int p3, String p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "labelName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "backgroundColor");
        this.labelName = p2;
        this.labelCount = p3;
        this.backgroundColor = p4;
        this.startLabel = p5;
        Integer v2_1 = Integer.valueOf(0);
        this.labelType = v2_1;
        this.itemType = v2_1;
        return;
    }

    public static synthetic com.yunke.repository.db.table.WechatFriendLabelCountModel copy$default(com.yunke.repository.db.table.WechatFriendLabelCountModel p0, String p1, int p2, String p3, boolean p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.labelName;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.labelCount;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.backgroundColor;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.startLabel;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.labelName;
    }

    public final int component2()
    {
        return this.labelCount;
    }

    public final String component3()
    {
        return this.backgroundColor;
    }

    public final boolean component4()
    {
        return this.startLabel;
    }

    public final com.yunke.repository.db.table.WechatFriendLabelCountModel copy(String p2, int p3, String p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "labelName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "backgroundColor");
        return new com.yunke.repository.db.table.WechatFriendLabelCountModel(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.db.table.WechatFriendLabelCountModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.labelName, ((com.yunke.repository.db.table.WechatFriendLabelCountModel) p5).labelName)) {
                    if (this.labelCount == ((com.yunke.repository.db.table.WechatFriendLabelCountModel) p5).labelCount) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.backgroundColor, ((com.yunke.repository.db.table.WechatFriendLabelCountModel) p5).backgroundColor)) {
                            if (this.startLabel == ((com.yunke.repository.db.table.WechatFriendLabelCountModel) p5).startLabel) {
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

    public final String getBackgroundColor()
    {
        return this.backgroundColor;
    }

    public final java.util.List getImageHead()
    {
        return this.imageHead;
    }

    public final Integer getItemType()
    {
        return this.itemType;
    }

    public final int getLabelCount()
    {
        return this.labelCount;
    }

    public final String getLabelName()
    {
        return this.labelName;
    }

    public final Integer getLabelType()
    {
        return this.labelType;
    }

    public final boolean getStartLabel()
    {
        return this.startLabel;
    }

    public int hashCode()
    {
        int v0_1 = ((((this.labelName.hashCode() * 31) + Integer.hashCode(this.labelCount)) * 31) + this.backgroundColor.hashCode());
        int v1_1 = this.startLabel;
        if (v1_1 != 0) {
            v1_1 = 1;
        }
        return ((v0_1 * 31) + v1_1);
    }

    public final boolean isSelect()
    {
        return this.isSelect;
    }

    public final void setBackgroundColor(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.backgroundColor = p2;
        return;
    }

    public final void setImageHead(java.util.List p1)
    {
        this.imageHead = p1;
        return;
    }

    public final void setItemType(Integer p1)
    {
        this.itemType = p1;
        return;
    }

    public final void setLabelCount(int p1)
    {
        this.labelCount = p1;
        return;
    }

    public final void setLabelName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.labelName = p2;
        return;
    }

    public final void setLabelType(Integer p1)
    {
        this.labelType = p1;
        return;
    }

    public final void setSelect(boolean p1)
    {
        this.isSelect = p1;
        return;
    }

    public final void setStartLabel(boolean p1)
    {
        this.startLabel = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.labelName;
        int v1 = this.labelCount;
        String v2 = this.backgroundColor;
        boolean v3 = this.startLabel;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("WechatFriendLabelCountModel(labelName=");
        v4_1.append(v0_0);
        v4_1.append(", labelCount=");
        v4_1.append(v1);
        v4_1.append(", backgroundColor=");
        v4_1.append(v2);
        v4_1.append(", startLabel=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
