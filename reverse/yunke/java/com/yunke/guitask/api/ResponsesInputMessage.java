package com.yunke.guitask.api;
public final class ResponsesInputMessage {
    private final java.util.List content;
    private final String role;

    public ResponsesInputMessage(String p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "role");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        this.role = p2;
        this.content = p3;
        return;
    }

    public static synthetic com.yunke.guitask.api.ResponsesInputMessage copy$default(com.yunke.guitask.api.ResponsesInputMessage p0, String p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.role;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.content;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.role;
    }

    public final java.util.List component2()
    {
        return this.content;
    }

    public final com.yunke.guitask.api.ResponsesInputMessage copy(String p1, java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "role");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "content");
        com.yunke.guitask.api.ResponsesInputMessage v0_2 = new com.yunke.guitask.api.ResponsesInputMessage;
        v0_2(p1, p2);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.guitask.api.ResponsesInputMessage)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.role, ((com.yunke.guitask.api.ResponsesInputMessage) p5).role)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.guitask.api.ResponsesInputMessage) p5).content)) {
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

    public final java.util.List getContent()
    {
        return this.content;
    }

    public final String getRole()
    {
        return this.role;
    }

    public int hashCode()
    {
        return ((this.role.hashCode() * 31) + this.content.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.role;
        String v3_1 = this.content;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("ResponsesInputMessage(role=");
        v1_1.append(v0_0);
        v1_1.append(", content=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
