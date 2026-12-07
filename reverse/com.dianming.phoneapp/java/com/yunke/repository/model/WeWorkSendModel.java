package com.yunke.repository.model;
public final class WeWorkSendModel {
    private java.util.List chooseFriends;
    private com.yunke.repository.model.WeWorkSendChooseModel chooseItem;
    private int isGrow;
    private String sendContent;

    public WeWorkSendModel()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public WeWorkSendModel(int p2, java.util.List p3, com.yunke.repository.model.WeWorkSendChooseModel p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "chooseFriends");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "sendContent");
        this.isGrow = p2;
        this.chooseFriends = p3;
        this.chooseItem = p4;
        this.sendContent = p5;
        return;
    }

    public synthetic WeWorkSendModel(int p1, java.util.List p2, com.yunke.repository.model.WeWorkSendChooseModel p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p1 = 2;
        }
        if ((p5 & 2) != 0) {
            p2 = new java.util.ArrayList();
        }
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        if ((p5 & 8) != 0) {
            p4 = "";
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.repository.model.WeWorkSendModel copy$default(com.yunke.repository.model.WeWorkSendModel p0, int p1, java.util.List p2, com.yunke.repository.model.WeWorkSendChooseModel p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.isGrow;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.chooseFriends;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.chooseItem;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.sendContent;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final int component1()
    {
        return this.isGrow;
    }

    public final java.util.List component2()
    {
        return this.chooseFriends;
    }

    public final com.yunke.repository.model.WeWorkSendChooseModel component3()
    {
        return this.chooseItem;
    }

    public final String component4()
    {
        return this.sendContent;
    }

    public final com.yunke.repository.model.WeWorkSendModel copy(int p2, java.util.List p3, com.yunke.repository.model.WeWorkSendChooseModel p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "chooseFriends");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "sendContent");
        return new com.yunke.repository.model.WeWorkSendModel(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.WeWorkSendModel)) {
                if (this.isGrow == ((com.yunke.repository.model.WeWorkSendModel) p5).isGrow) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.chooseFriends, ((com.yunke.repository.model.WeWorkSendModel) p5).chooseFriends)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.chooseItem, ((com.yunke.repository.model.WeWorkSendModel) p5).chooseItem)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.sendContent, ((com.yunke.repository.model.WeWorkSendModel) p5).sendContent)) {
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

    public final java.util.List getChooseFriends()
    {
        return this.chooseFriends;
    }

    public final com.yunke.repository.model.WeWorkSendChooseModel getChooseItem()
    {
        return this.chooseItem;
    }

    public final String getSendContent()
    {
        return this.sendContent;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_7 = (((Integer.hashCode(this.isGrow) * 31) + this.chooseFriends.hashCode()) * 31);
        int v1_5 = this.chooseItem;
        if (v1_5 != 0) {
            v1_0 = v1_5.hashCode();
        } else {
            v1_0 = 0;
        }
        return (((v0_7 + v1_0) * 31) + this.sendContent.hashCode());
    }

    public final int isGrow()
    {
        return this.isGrow;
    }

    public final void setChooseFriends(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.chooseFriends = p2;
        return;
    }

    public final void setChooseItem(com.yunke.repository.model.WeWorkSendChooseModel p1)
    {
        this.chooseItem = p1;
        return;
    }

    public final void setGrow(int p1)
    {
        this.isGrow = p1;
        return;
    }

    public final void setSendContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.sendContent = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.isGrow;
        java.util.List v1 = this.chooseFriends;
        com.yunke.repository.model.WeWorkSendChooseModel v2 = this.chooseItem;
        String v3 = this.sendContent;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("WeWorkSendModel(isGrow=");
        v4_1.append(v0_0);
        v4_1.append(", chooseFriends=");
        v4_1.append(v1);
        v4_1.append(", chooseItem=");
        v4_1.append(v2);
        v4_1.append(", sendContent=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
