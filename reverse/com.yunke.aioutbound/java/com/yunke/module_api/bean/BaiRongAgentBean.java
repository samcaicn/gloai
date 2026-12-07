package com.yunke.module_api.bean;
public final class BaiRongAgentBean {
    private final String agentCode;
    private final String agentName;
    private final String band;

    public BaiRongAgentBean(String p1, String p2, String p3)
    {
        p1.getClass();
        p2.getClass();
        this.agentName = p1;
        this.agentCode = p2;
        this.band = p3;
        return;
    }

    public static synthetic com.yunke.module_api.bean.BaiRongAgentBean copy$default(com.yunke.module_api.bean.BaiRongAgentBean p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.agentName;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.agentCode;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.band;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.agentName;
    }

    public final String component2()
    {
        return this.agentCode;
    }

    public final String component3()
    {
        return this.band;
    }

    public final com.yunke.module_api.bean.BaiRongAgentBean copy(String p1, String p2, String p3)
    {
        p1.getClass();
        p2.getClass();
        this = new com.yunke.module_api.bean.BaiRongAgentBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.BaiRongAgentBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.agentName, ((com.yunke.module_api.bean.BaiRongAgentBean) p5).agentName)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.agentCode, ((com.yunke.module_api.bean.BaiRongAgentBean) p5).agentCode)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.band, ((com.yunke.module_api.bean.BaiRongAgentBean) p5).band)) {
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

    public final String getAgentCode()
    {
        return this.agentCode;
    }

    public final String getAgentName()
    {
        return this.agentName;
    }

    public final String getBand()
    {
        return this.band;
    }

    public int hashCode()
    {
        int v3_1;
        int v0_4 = ax3.b((this.agentName.hashCode() * 31), 31, this.agentCode);
        int v3_2 = this.band;
        if (v3_2 != 0) {
            v3_1 = v3_2.hashCode();
        } else {
            v3_1 = 0;
        }
        return (v0_4 + v3_1);
    }

    public final boolean isBand()
    {
        return kotlin.jvm.internal.Intrinsics.areEqual(this.band, "1");
    }

    public String toString()
    {
        return ee.k(qq0.m("BaiRongAgentBean(agentName=", this.agentName, ", agentCode=", this.agentCode, ", band="), this.band, ")");
    }
}
