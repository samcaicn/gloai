package com.yunke.home.model.response;
public final class BusinessChatChoice {
    private final String finish_reason;
    private final int index;
    private final com.yunke.home.model.response.BusinessChatMessageResponse message;

    public BusinessChatChoice(int p2, com.yunke.home.model.response.BusinessChatMessageResponse p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        this.index = p2;
        this.message = p3;
        this.finish_reason = p4;
        return;
    }

    public static synthetic com.yunke.home.model.response.BusinessChatChoice copy$default(com.yunke.home.model.response.BusinessChatChoice p0, int p1, com.yunke.home.model.response.BusinessChatMessageResponse p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.index;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.message;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.finish_reason;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.index;
    }

    public final com.yunke.home.model.response.BusinessChatMessageResponse component2()
    {
        return this.message;
    }

    public final String component3()
    {
        return this.finish_reason;
    }

    public final com.yunke.home.model.response.BusinessChatChoice copy(int p1, com.yunke.home.model.response.BusinessChatMessageResponse p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        com.yunke.home.model.response.BusinessChatChoice v0_1 = new com.yunke.home.model.response.BusinessChatChoice;
        v0_1(p1, p2, p3);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.BusinessChatChoice)) {
                if (this.index == ((com.yunke.home.model.response.BusinessChatChoice) p5).index) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.home.model.response.BusinessChatChoice) p5).message)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.finish_reason, ((com.yunke.home.model.response.BusinessChatChoice) p5).finish_reason)) {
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

    public final String getFinish_reason()
    {
        return this.finish_reason;
    }

    public final int getIndex()
    {
        return this.index;
    }

    public final com.yunke.home.model.response.BusinessChatMessageResponse getMessage()
    {
        return this.message;
    }

    public int hashCode()
    {
        int v2_1;
        int v0_5 = (((Integer.hashCode(this.index) * 31) + this.message.hashCode()) * 31);
        int v2_2 = this.finish_reason;
        if (v2_2 != 0) {
            v2_1 = v2_2.hashCode();
        } else {
            v2_1 = 0;
        }
        return (v0_5 + v2_1);
    }

    public String toString()
    {
        String v0_0 = this.index;
        com.yunke.home.model.response.BusinessChatMessageResponse v1 = this.message;
        String v4_3 = this.finish_reason;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("BusinessChatChoice(index=");
        v2_1.append(v0_0);
        v2_1.append(", message=");
        v2_1.append(v1);
        v2_1.append(", finish_reason=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
