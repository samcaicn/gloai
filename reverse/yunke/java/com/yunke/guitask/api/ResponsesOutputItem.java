package com.yunke.guitask.api;
public final class ResponsesOutputItem {
    private final java.util.List content;
    private final String role;
    private final String type;

    public ResponsesOutputItem()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public ResponsesOutputItem(String p1, String p2, java.util.List p3)
    {
        this.type = p1;
        this.role = p2;
        this.content = p3;
        return;
    }

    public synthetic ResponsesOutputItem(String p2, String p3, java.util.List p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.guitask.api.ResponsesOutputItem copy$default(com.yunke.guitask.api.ResponsesOutputItem p0, String p1, String p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.type;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.role;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.content;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.type;
    }

    public final String component2()
    {
        return this.role;
    }

    public final java.util.List component3()
    {
        return this.content;
    }

    public final com.yunke.guitask.api.ResponsesOutputItem copy(String p1, String p2, java.util.List p3)
    {
        this = new com.yunke.guitask.api.ResponsesOutputItem;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.guitask.api.ResponsesOutputItem)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.guitask.api.ResponsesOutputItem) p5).type)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.role, ((com.yunke.guitask.api.ResponsesOutputItem) p5).role)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.guitask.api.ResponsesOutputItem) p5).content)) {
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
            return 1;
        }
    }

    public final java.util.List getContent()
    {
        return this.content;
    }

    public final String getRole()
    {
        return this.role;
    }

    public final String getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.type;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        int v2_0;
        int v0_5 = (v0_4 * 31);
        int v2_1 = this.role;
        if (v2_1 != 0) {
            v2_0 = v2_1.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_5 + v2_0) * 31);
        java.util.List v3_1 = this.content;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public String toString()
    {
        String v0_0 = this.type;
        String v1 = this.role;
        String v4_3 = this.content;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("ResponsesOutputItem(type=");
        v2_1.append(v0_0);
        v2_1.append(", role=");
        v2_1.append(v1);
        v2_1.append(", content=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
