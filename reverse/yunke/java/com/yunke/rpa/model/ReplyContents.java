package com.yunke.rpa.model;
public final class ReplyContents {
    private final String content;
    private final Integer type;

    public ReplyContents(Integer p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        this.type = p2;
        this.content = p3;
        return;
    }

    public synthetic ReplyContents(Integer p1, String p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = Integer.valueOf(1);
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.rpa.model.ReplyContents copy$default(com.yunke.rpa.model.ReplyContents p0, Integer p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.type;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.content;
        }
        return p0.copy(p1, p2);
    }

    public final Integer component1()
    {
        return this.type;
    }

    public final String component2()
    {
        return this.content;
    }

    public final com.yunke.rpa.model.ReplyContents copy(Integer p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "content");
        com.yunke.rpa.model.ReplyContents v0_1 = new com.yunke.rpa.model.ReplyContents;
        v0_1(p1, p2);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.rpa.model.ReplyContents)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.rpa.model.ReplyContents) p5).type)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.rpa.model.ReplyContents) p5).content)) {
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
            return 1;
        }
    }

    public final String getContent()
    {
        return this.content;
    }

    public final Integer getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v0_1;
        int v0_0 = this.type;
        if (v0_0 != 0) {
            v0_1 = v0_0.hashCode();
        } else {
            v0_1 = 0;
        }
        return (this.content.hashCode() + (v0_1 * 31));
    }

    public String toString()
    {
        String v0_0 = this.type;
        String v3_1 = this.content;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("ReplyContents(type=");
        v1_1.append(v0_0);
        v1_1.append(", content=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
