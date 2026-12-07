package com.yunke.home.model.response;
public final class AgentResponse {
    private final java.util.List agents;
    private final int limit;
    private final int offset;
    private final int total_count;

    public AgentResponse(java.util.List p1, int p2, int p3, int p4)
    {
        this.agents = p1;
        this.total_count = p2;
        this.limit = p3;
        this.offset = p4;
        return;
    }

    public static synthetic com.yunke.home.model.response.AgentResponse copy$default(com.yunke.home.model.response.AgentResponse p0, java.util.List p1, int p2, int p3, int p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.agents;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.total_count;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.limit;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.offset;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final java.util.List component1()
    {
        return this.agents;
    }

    public final int component2()
    {
        return this.total_count;
    }

    public final int component3()
    {
        return this.limit;
    }

    public final int component4()
    {
        return this.offset;
    }

    public final com.yunke.home.model.response.AgentResponse copy(java.util.List p1, int p2, int p3, int p4)
    {
        this = new com.yunke.home.model.response.AgentResponse;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.AgentResponse)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.agents, ((com.yunke.home.model.response.AgentResponse) p5).agents)) {
                    if (this.total_count == ((com.yunke.home.model.response.AgentResponse) p5).total_count) {
                        if (this.limit == ((com.yunke.home.model.response.AgentResponse) p5).limit) {
                            if (this.offset == ((com.yunke.home.model.response.AgentResponse) p5).offset) {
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

    public final java.util.List getAgents()
    {
        return this.agents;
    }

    public final int getLimit()
    {
        return this.limit;
    }

    public final int getOffset()
    {
        return this.offset;
    }

    public final int getTotal_count()
    {
        return this.total_count;
    }

    public int hashCode()
    {
        int v0_5;
        int v0_0 = this.agents;
        if (v0_0 != 0) {
            v0_5 = v0_0.hashCode();
        } else {
            v0_5 = 0;
        }
        return ((((((v0_5 * 31) + Integer.hashCode(this.total_count)) * 31) + Integer.hashCode(this.limit)) * 31) + Integer.hashCode(this.offset));
    }

    public String toString()
    {
        String v0_0 = this.agents;
        int v1 = this.total_count;
        int v2 = this.limit;
        String v5_3 = this.offset;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("AgentResponse(agents=");
        v3_1.append(v0_0);
        v3_1.append(", total_count=");
        v3_1.append(v1);
        v3_1.append(", limit=");
        v3_1.append(v2);
        v3_1.append(", offset=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
