package com.yunke.common.net.entity;
public final class FriendVerificationAssTemplateModel {
    private int assId;
    private java.util.List contents;
    private String name;
    private int sendCardToWecom;
    private java.util.List wecoms;

    public FriendVerificationAssTemplateModel()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public FriendVerificationAssTemplateModel(int p2, String p3, int p4, java.util.List p5, java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "contents");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "wecoms");
        this.assId = p2;
        this.name = p3;
        this.sendCardToWecom = p4;
        this.contents = p5;
        this.wecoms = p6;
        return;
    }

    public synthetic FriendVerificationAssTemplateModel(int p2, String p3, int p4, java.util.List p5, java.util.List p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = 0;
        }
        if ((p7 & 2) != 0) {
            p3 = "";
        }
        if ((p7 & 4) != 0) {
            p4 = 0;
        }
        if ((p7 & 8) != 0) {
            p5 = kotlin.collections.CollectionsKt.emptyList();
        }
        if ((p7 & 16) != 0) {
            p6 = kotlin.collections.CollectionsKt.emptyList();
        }
        this(p2, p3, p4, p5, p6);
        return;
    }

    public static synthetic com.yunke.common.net.entity.FriendVerificationAssTemplateModel copy$default(com.yunke.common.net.entity.FriendVerificationAssTemplateModel p0, int p1, String p2, int p3, java.util.List p4, java.util.List p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.assId;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.sendCardToWecom;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.contents;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.wecoms;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final int component1()
    {
        return this.assId;
    }

    public final String component2()
    {
        return this.name;
    }

    public final int component3()
    {
        return this.sendCardToWecom;
    }

    public final java.util.List component4()
    {
        return this.contents;
    }

    public final java.util.List component5()
    {
        return this.wecoms;
    }

    public final com.yunke.common.net.entity.FriendVerificationAssTemplateModel copy(int p8, String p9, int p10, java.util.List p11, java.util.List p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "contents");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "wecoms");
        return new com.yunke.common.net.entity.FriendVerificationAssTemplateModel(p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.FriendVerificationAssTemplateModel)) {
                if (this.assId == ((com.yunke.common.net.entity.FriendVerificationAssTemplateModel) p5).assId) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.common.net.entity.FriendVerificationAssTemplateModel) p5).name)) {
                        if (this.sendCardToWecom == ((com.yunke.common.net.entity.FriendVerificationAssTemplateModel) p5).sendCardToWecom) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.contents, ((com.yunke.common.net.entity.FriendVerificationAssTemplateModel) p5).contents)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.wecoms, ((com.yunke.common.net.entity.FriendVerificationAssTemplateModel) p5).wecoms)) {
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
            return 1;
        }
    }

    public final int getAssId()
    {
        return this.assId;
    }

    public final java.util.List getContents()
    {
        return this.contents;
    }

    public final String getName()
    {
        return this.name;
    }

    public final int getSendCardToWecom()
    {
        return this.sendCardToWecom;
    }

    public final java.util.List getWecoms()
    {
        return this.wecoms;
    }

    public int hashCode()
    {
        return ((((((((Integer.hashCode(this.assId) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.sendCardToWecom)) * 31) + this.contents.hashCode()) * 31) + this.wecoms.hashCode());
    }

    public final void setAssId(int p1)
    {
        this.assId = p1;
        return;
    }

    public final void setContents(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.contents = p2;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setSendCardToWecom(int p1)
    {
        this.sendCardToWecom = p1;
        return;
    }

    public final void setWecoms(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.wecoms = p2;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("FriendVerificationAssTemplateModel(assId=");
        v0_1.append(this.assId);
        v0_1.append(", name=");
        v0_1.append(this.name);
        v0_1.append(", sendCardToWecom=");
        v0_1.append(this.sendCardToWecom);
        v0_1.append(", contents=");
        v0_1.append(this.contents);
        v0_1.append(", wecoms=");
        v0_1.append(this.wecoms);
        v0_1.append(41);
        return v0_1.toString();
    }
}
