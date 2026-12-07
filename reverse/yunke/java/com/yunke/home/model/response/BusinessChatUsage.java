package com.yunke.home.model.response;
public final class BusinessChatUsage {
    private final int completion_tokens;
    private final Integer cost;
    private final int prompt_tokens;
    private final int total_tokens;

    public BusinessChatUsage(int p1, int p2, int p3, Integer p4)
    {
        this.prompt_tokens = p1;
        this.completion_tokens = p2;
        this.total_tokens = p3;
        this.cost = p4;
        return;
    }

    public synthetic BusinessChatUsage(int p1, int p2, int p3, Integer p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.home.model.response.BusinessChatUsage copy$default(com.yunke.home.model.response.BusinessChatUsage p0, int p1, int p2, int p3, Integer p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.prompt_tokens;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.completion_tokens;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.total_tokens;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.cost;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final int component1()
    {
        return this.prompt_tokens;
    }

    public final int component2()
    {
        return this.completion_tokens;
    }

    public final int component3()
    {
        return this.total_tokens;
    }

    public final Integer component4()
    {
        return this.cost;
    }

    public final com.yunke.home.model.response.BusinessChatUsage copy(int p1, int p2, int p3, Integer p4)
    {
        this = new com.yunke.home.model.response.BusinessChatUsage;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.BusinessChatUsage)) {
                if (this.prompt_tokens == ((com.yunke.home.model.response.BusinessChatUsage) p5).prompt_tokens) {
                    if (this.completion_tokens == ((com.yunke.home.model.response.BusinessChatUsage) p5).completion_tokens) {
                        if (this.total_tokens == ((com.yunke.home.model.response.BusinessChatUsage) p5).total_tokens) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.cost, ((com.yunke.home.model.response.BusinessChatUsage) p5).cost)) {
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

    public final int getCompletion_tokens()
    {
        return this.completion_tokens;
    }

    public final Integer getCost()
    {
        return this.cost;
    }

    public final int getPrompt_tokens()
    {
        return this.prompt_tokens;
    }

    public final int getTotal_tokens()
    {
        return this.total_tokens;
    }

    public int hashCode()
    {
        int v2_2;
        int v0_2 = (((((Integer.hashCode(this.prompt_tokens) * 31) + Integer.hashCode(this.completion_tokens)) * 31) + Integer.hashCode(this.total_tokens)) * 31);
        int v2_1 = this.cost;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        return (v0_2 + v2_2);
    }

    public String toString()
    {
        String v0_0 = this.prompt_tokens;
        int v1 = this.completion_tokens;
        int v2 = this.total_tokens;
        String v5_3 = this.cost;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("BusinessChatUsage(prompt_tokens=");
        v3_1.append(v0_0);
        v3_1.append(", completion_tokens=");
        v3_1.append(v1);
        v3_1.append(", total_tokens=");
        v3_1.append(v2);
        v3_1.append(", cost=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
