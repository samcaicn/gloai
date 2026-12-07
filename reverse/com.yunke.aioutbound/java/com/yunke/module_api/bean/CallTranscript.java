package com.yunke.module_api.bean;
public final class CallTranscript {
    private final java.util.List lines;
    private final String message;

    public CallTranscript()
    {
        this(0, 0, 3, 0);
        return;
    }

    public CallTranscript(java.util.List p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this.lines = p1;
        this.message = p2;
        return;
    }

    public synthetic CallTranscript(java.util.List p1, String p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = kotlin.collections.CollectionsKt.emptyList();
        }
        if ((p3 & 2) != 0) {
            p2 = "";
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.module_api.bean.CallTranscript copy$default(com.yunke.module_api.bean.CallTranscript p0, java.util.List p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.lines;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.message;
        }
        return p0.copy(p1, p2);
    }

    public final java.util.List component1()
    {
        return this.lines;
    }

    public final String component2()
    {
        return this.message;
    }

    public final com.yunke.module_api.bean.CallTranscript copy(java.util.List p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this = new com.yunke.module_api.bean.CallTranscript;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.CallTranscript)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.lines, ((com.yunke.module_api.bean.CallTranscript) p5).lines)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.module_api.bean.CallTranscript) p5).message)) {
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

    public final java.util.List getLines()
    {
        return this.lines;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public int hashCode()
    {
        return (this.message.hashCode() + (this.lines.hashCode() * 31));
    }

    public String toString()
    {
        String v0_0 = this.lines;
        String v3_1 = this.message;
        StringBuilder v1_1 = new StringBuilder("CallTranscript(lines=");
        v1_1.append(v0_0);
        v1_1.append(", message=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
