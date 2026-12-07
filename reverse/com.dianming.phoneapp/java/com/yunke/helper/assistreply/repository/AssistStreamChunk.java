package com.yunke.helper.assistreply.repository;
public final class AssistStreamChunk {
    public static final int $stable;
    private final Integer index;
    private final String reply;
    private final String text;
    private final String type;

    static AssistStreamChunk()
    {
        return;
    }

    public AssistStreamChunk()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public AssistStreamChunk(Integer p1, String p2, String p3, String p4)
    {
        this.index = p1;
        this.text = p2;
        this.type = p3;
        this.reply = p4;
        return;
    }

    public synthetic AssistStreamChunk(Integer p2, String p3, String p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.helper.assistreply.repository.AssistStreamChunk copy$default(com.yunke.helper.assistreply.repository.AssistStreamChunk p0, Integer p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.index;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.text;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.type;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.reply;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final Integer component1()
    {
        return this.index;
    }

    public final String component2()
    {
        return this.text;
    }

    public final String component3()
    {
        return this.type;
    }

    public final String component4()
    {
        return this.reply;
    }

    public final com.yunke.helper.assistreply.repository.AssistStreamChunk copy(Integer p2, String p3, String p4, String p5)
    {
        return new com.yunke.helper.assistreply.repository.AssistStreamChunk(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.assistreply.repository.AssistStreamChunk)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.index, ((com.yunke.helper.assistreply.repository.AssistStreamChunk) p5).index)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.text, ((com.yunke.helper.assistreply.repository.AssistStreamChunk) p5).text)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.helper.assistreply.repository.AssistStreamChunk) p5).type)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.reply, ((com.yunke.helper.assistreply.repository.AssistStreamChunk) p5).reply)) {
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

    public final Integer getIndex()
    {
        return this.index;
    }

    public final String getReply()
    {
        return this.reply;
    }

    public final String getText()
    {
        return this.text;
    }

    public final String getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v0_6;
        int v0_0 = this.index;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        String v2_0;
        int v0_7 = (v0_6 * 31);
        String v2_4 = this.text;
        if (v2_4 != null) {
            v2_0 = v2_4.hashCode();
        } else {
            v2_0 = 0;
        }
        String v2_2;
        int v0_2 = ((v0_7 + v2_0) * 31);
        String v2_1 = this.type;
        if (v2_1 != null) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v0_4 = ((v0_2 + v2_2) * 31);
        String v2_3 = this.reply;
        if (v2_3 != null) {
            v1 = v2_3.hashCode();
        }
        return (v0_4 + v1);
    }

    public String toString()
    {
        String v0_0 = this.index;
        String v1 = this.text;
        String v2 = this.type;
        String v3 = this.reply;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("AssistStreamChunk(index=");
        v4_1.append(v0_0);
        v4_1.append(", text=");
        v4_1.append(v1);
        v4_1.append(", type=");
        v4_1.append(v2);
        v4_1.append(", reply=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
