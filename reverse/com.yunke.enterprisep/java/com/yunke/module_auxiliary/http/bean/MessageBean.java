package com.yunke.module_auxiliary.http.bean;
public final class MessageBean implements java.io.Serializable {
    private final String content;
    private final String role;

    public MessageBean(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "role");
        this.content = p2;
        this.role = p3;
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.MessageBean copy$default(com.yunke.module_auxiliary.http.bean.MessageBean p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.content;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.role;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.content;
    }

    public final String component2()
    {
        return this.role;
    }

    public final com.yunke.module_auxiliary.http.bean.MessageBean copy(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "role");
        return new com.yunke.module_auxiliary.http.bean.MessageBean(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.http.bean.MessageBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.module_auxiliary.http.bean.MessageBean) p5).content)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.role, ((com.yunke.module_auxiliary.http.bean.MessageBean) p5).role)) {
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
        return (this.role.hashCode() + (this.content.hashCode() * 31));
    }

    public String toString()
    {
        return g.m("MessageBean(content=", this.content, ", role=", this.role, ")");
    }
}
