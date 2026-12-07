package com.yunke.live.model.response;
public final class ChatOutputItem {
    private final java.util.List content;
    private final String id;
    private final String role;
    private final String status;
    private final java.util.List summary;
    private final String type;

    public ChatOutputItem()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public ChatOutputItem(String p1, String p2, String p3, String p4, java.util.List p5, java.util.List p6)
    {
        this.id = p1;
        this.type = p2;
        this.role = p3;
        this.status = p4;
        this.content = p5;
        this.summary = p6;
        return;
    }

    public synthetic ChatOutputItem(String p2, String p3, String p4, String p5, java.util.List p6, java.util.List p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 0;
        }
        if ((p8 & 2) != 0) {
            p3 = 0;
        }
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        if ((p8 & 32) != 0) {
            p7 = 0;
        }
        this(p2, p3, p4, p5, p6, p7);
        return;
    }

    public static synthetic com.yunke.live.model.response.ChatOutputItem copy$default(com.yunke.live.model.response.ChatOutputItem p0, String p1, String p2, String p3, String p4, java.util.List p5, java.util.List p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.type;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.role;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.status;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.content;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.summary;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.type;
    }

    public final String component3()
    {
        return this.role;
    }

    public final String component4()
    {
        return this.status;
    }

    public final java.util.List component5()
    {
        return this.content;
    }

    public final java.util.List component6()
    {
        return this.summary;
    }

    public final com.yunke.live.model.response.ChatOutputItem copy(String p1, String p2, String p3, String p4, java.util.List p5, java.util.List p6)
    {
        return new com.yunke.live.model.response.ChatOutputItem(p1, p2, p3, p4, p5, p6);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.live.model.response.ChatOutputItem)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.live.model.response.ChatOutputItem) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.live.model.response.ChatOutputItem) p5).type)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.role, ((com.yunke.live.model.response.ChatOutputItem) p5).role)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.status, ((com.yunke.live.model.response.ChatOutputItem) p5).status)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.live.model.response.ChatOutputItem) p5).content)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.summary, ((com.yunke.live.model.response.ChatOutputItem) p5).summary)) {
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
            return 1;
        }
    }

    public final java.util.List getContent()
    {
        return this.content;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getRole()
    {
        return this.role;
    }

    public final String getStatus()
    {
        return this.status;
    }

    public final java.util.List getSummary()
    {
        return this.summary;
    }

    public final String getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v0_10;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_10 = v0_0.hashCode();
        } else {
            v0_10 = 0;
        }
        int v2_0;
        int v0_11 = (v0_10 * 31);
        int v2_7 = this.type;
        if (v2_7 != 0) {
            v2_0 = v2_7.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_11 + v2_0) * 31);
        int v2_1 = this.role;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.status;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.content;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v0_8 = ((v0_6 + v2_6) * 31);
        java.util.List v3_1 = this.summary;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_8 + v1);
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.type;
        String v2 = this.role;
        String v3 = this.status;
        java.util.List v4 = this.content;
        String v7_3 = this.summary;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("ChatOutputItem(id=");
        v5_1.append(v0_0);
        v5_1.append(", type=");
        v5_1.append(v1);
        v5_1.append(", role=");
        v5_1.append(v2);
        v5_1.append(", status=");
        v5_1.append(v3);
        v5_1.append(", content=");
        v5_1.append(v4);
        v5_1.append(", summary=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }
}
