package com.yunke.aioutbound.bean;
public final class CallingChatBean {
    private final String content;
    private final com.yunke.aioutbound.bean.ChatEnum type;

    public CallingChatBean(String p1, com.yunke.aioutbound.bean.ChatEnum p2)
    {
        p1.getClass();
        p2.getClass();
        this.content = p1;
        this.type = p2;
        return;
    }

    public static synthetic com.yunke.aioutbound.bean.CallingChatBean copy$default(com.yunke.aioutbound.bean.CallingChatBean p0, String p1, com.yunke.aioutbound.bean.ChatEnum p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.content;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.type;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.content;
    }

    public final com.yunke.aioutbound.bean.ChatEnum component2()
    {
        return this.type;
    }

    public final com.yunke.aioutbound.bean.CallingChatBean copy(String p1, com.yunke.aioutbound.bean.ChatEnum p2)
    {
        p1.getClass();
        p2.getClass();
        this = new com.yunke.aioutbound.bean.CallingChatBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aioutbound.bean.CallingChatBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.aioutbound.bean.CallingChatBean) p5).content)) {
                    if (this.type == ((com.yunke.aioutbound.bean.CallingChatBean) p5).type) {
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

    public final com.yunke.aioutbound.bean.ChatEnum getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return (this.type.hashCode() + (this.content.hashCode() * 31));
    }

    public String toString()
    {
        String v0_0 = this.content;
        String v3_1 = this.type;
        StringBuilder v1_1 = new StringBuilder("CallingChatBean(content=");
        v1_1.append(v0_0);
        v1_1.append(", type=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
