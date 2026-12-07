package com.yunke.module_api.bean;
public final class PromptBean implements java.io.Serializable {
    private final String content;
    private final String defaultReply;
    private final String kcb;
    private final String listen;
    private final Integer openHistoryMessage;

    public PromptBean(String p1, Integer p2, String p3, String p4, String p5)
    {
        this.content = p1;
        this.openHistoryMessage = p2;
        this.defaultReply = p3;
        this.kcb = p4;
        this.listen = p5;
        return;
    }

    public static synthetic com.yunke.module_api.bean.PromptBean copy$default(com.yunke.module_api.bean.PromptBean p0, String p1, Integer p2, String p3, String p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.content;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.openHistoryMessage;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.defaultReply;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.kcb;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.listen;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.content;
    }

    public final Integer component2()
    {
        return this.openHistoryMessage;
    }

    public final String component3()
    {
        return this.defaultReply;
    }

    public final String component4()
    {
        return this.kcb;
    }

    public final String component5()
    {
        return this.listen;
    }

    public final com.yunke.module_api.bean.PromptBean copy(String p1, Integer p2, String p3, String p4, String p5)
    {
        return new com.yunke.module_api.bean.PromptBean(p1, p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.PromptBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.module_api.bean.PromptBean) p5).content)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.openHistoryMessage, ((com.yunke.module_api.bean.PromptBean) p5).openHistoryMessage)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.defaultReply, ((com.yunke.module_api.bean.PromptBean) p5).defaultReply)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.kcb, ((com.yunke.module_api.bean.PromptBean) p5).kcb)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.listen, ((com.yunke.module_api.bean.PromptBean) p5).listen)) {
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

    public final String getContent()
    {
        return this.content;
    }

    public final String getDefaultReply()
    {
        return this.defaultReply;
    }

    public final String getKcb()
    {
        return this.kcb;
    }

    public final String getListen()
    {
        return this.listen;
    }

    public final Integer getOpenHistoryMessage()
    {
        return this.openHistoryMessage;
    }

    public int hashCode()
    {
        int v0_8;
        int v0_0 = this.content;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_8 = v0_0.hashCode();
        } else {
            v0_8 = 0;
        }
        int v2_0;
        int v0_9 = (v0_8 * 31);
        int v2_5 = this.openHistoryMessage;
        if (v2_5 != 0) {
            v2_0 = v2_5.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_9 + v2_0) * 31);
        int v2_1 = this.defaultReply;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.kcb;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v0_6 = ((v0_4 + v2_4) * 31);
        String v3_1 = this.listen;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_6 + v1);
    }

    public String toString()
    {
        String v0_0 = this.content;
        String v1_0 = this.openHistoryMessage;
        String v2 = this.defaultReply;
        String v3 = this.kcb;
        String v6_2 = this.listen;
        StringBuilder v4_1 = new StringBuilder("PromptBean(content=");
        v4_1.append(v0_0);
        v4_1.append(", openHistoryMessage=");
        v4_1.append(v1_0);
        v4_1.append(", defaultReply=");
        qq0.x(v4_1, v2, ", kcb=", v3, ", listen=");
        return ee.k(v4_1, v6_2, ")");
    }
}
