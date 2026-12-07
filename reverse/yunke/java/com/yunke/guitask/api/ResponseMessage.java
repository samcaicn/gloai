package com.yunke.guitask.api;
public final class ResponseMessage {
    private final String content;
    private final String role;

    public ResponseMessage(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "role");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        this.role = p2;
        this.content = p3;
        return;
    }

    public static synthetic com.yunke.guitask.api.ResponseMessage copy$default(com.yunke.guitask.api.ResponseMessage p0, String p1, String p2, int p3, Object p4)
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

    public final String component2()
    {
        return this.content;
    }

    public final com.yunke.guitask.api.ResponseMessage copy(String p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "role");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "content");
        com.yunke.guitask.api.ResponseMessage v0_2 = new com.yunke.guitask.api.ResponseMessage;
        v0_2(p1, p2);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.guitask.api.ResponseMessage)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.role, ((com.yunke.guitask.api.ResponseMessage) p5).role)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.guitask.api.ResponseMessage) p5).content)) {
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
        v1_1.append("ResponseMessage(role=");
        v1_1.append(v0_0);
        v1_1.append(", content=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
