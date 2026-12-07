package com.yunke.common.net.request.phrasery;
public final class AuBody implements com.yunke.common.net.request.Body {
    private Integer groupId;
    private String id;
    private java.util.List keywords;
    private String materialTitle;
    private java.util.List msgs;

    public AuBody()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public AuBody(String p2, Integer p3, java.util.List p4, java.util.List p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "materialTitle");
        this.id = p2;
        this.groupId = p3;
        this.keywords = p4;
        this.msgs = p5;
        this.materialTitle = p6;
        return;
    }

    public synthetic AuBody(String p2, Integer p3, java.util.List p4, java.util.List p5, String p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = 0;
        }
        if ((p7 & 2) != 0) {
            p3 = 0;
        }
        if ((p7 & 4) != 0) {
            p4 = 0;
        }
        if ((p7 & 8) != 0) {
            p5 = 0;
        }
        if ((p7 & 16) != 0) {
            p6 = "";
        }
        this(p2, p3, p4, p5, p6);
        return;
    }

    public static synthetic com.yunke.common.net.request.phrasery.AuBody copy$default(com.yunke.common.net.request.phrasery.AuBody p0, String p1, Integer p2, java.util.List p3, java.util.List p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.groupId;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.keywords;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.msgs;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.materialTitle;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.id;
    }

    public final Integer component2()
    {
        return this.groupId;
    }

    public final java.util.List component3()
    {
        return this.keywords;
    }

    public final java.util.List component4()
    {
        return this.msgs;
    }

    public final String component5()
    {
        return this.materialTitle;
    }

    public final com.yunke.common.net.request.phrasery.AuBody copy(String p8, Integer p9, java.util.List p10, java.util.List p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "materialTitle");
        return new com.yunke.common.net.request.phrasery.AuBody(p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.request.phrasery.AuBody)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.common.net.request.phrasery.AuBody) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupId, ((com.yunke.common.net.request.phrasery.AuBody) p5).groupId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.keywords, ((com.yunke.common.net.request.phrasery.AuBody) p5).keywords)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgs, ((com.yunke.common.net.request.phrasery.AuBody) p5).msgs)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.materialTitle, ((com.yunke.common.net.request.phrasery.AuBody) p5).materialTitle)) {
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

    public final Integer getGroupId()
    {
        return this.groupId;
    }

    public final String getId()
    {
        return this.id;
    }

    public final java.util.List getKeywords()
    {
        return this.keywords;
    }

    public final String getMaterialTitle()
    {
        return this.materialTitle;
    }

    public final java.util.List getMsgs()
    {
        return this.msgs;
    }

    public int hashCode()
    {
        int v0_8;
        int v0_0 = this.id;
        int v1_0 = 0;
        if (v0_0 != 0) {
            v0_8 = v0_0.hashCode();
        } else {
            v0_8 = 0;
        }
        java.util.List v2_0;
        int v0_9 = (v0_8 * 31);
        java.util.List v2_4 = this.groupId;
        if (v2_4 != null) {
            v2_0 = v2_4.hashCode();
        } else {
            v2_0 = 0;
        }
        java.util.List v2_2;
        int v0_2 = ((v0_9 + v2_0) * 31);
        java.util.List v2_1 = this.keywords;
        if (v2_1 != null) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v0_4 = ((v0_2 + v2_2) * 31);
        java.util.List v2_3 = this.msgs;
        if (v2_3 != null) {
            v1_0 = v2_3.hashCode();
        }
        return (((v0_4 + v1_0) * 31) + this.materialTitle.hashCode());
    }

    public final void setGroupId(Integer p1)
    {
        this.groupId = p1;
        return;
    }

    public final void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public final void setKeywords(java.util.List p1)
    {
        this.keywords = p1;
        return;
    }

    public final void setMaterialTitle(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.materialTitle = p2;
        return;
    }

    public final void setMsgs(java.util.List p1)
    {
        this.msgs = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("AuBody(id=");
        v0_1.append(this.id);
        v0_1.append(", groupId=");
        v0_1.append(this.groupId);
        v0_1.append(", keywords=");
        v0_1.append(this.keywords);
        v0_1.append(", msgs=");
        v0_1.append(this.msgs);
        v0_1.append(", materialTitle=");
        v0_1.append(this.materialTitle);
        v0_1.append(41);
        return v0_1.toString();
    }
}
