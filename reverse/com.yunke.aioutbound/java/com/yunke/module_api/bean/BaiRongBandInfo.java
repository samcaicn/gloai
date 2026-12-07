package com.yunke.module_api.bean;
public final class BaiRongBandInfo {
    private final String agentCode;
    private final String type;

    public BaiRongBandInfo(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this.agentCode = p1;
        this.type = p2;
        return;
    }

    public static synthetic com.yunke.module_api.bean.BaiRongBandInfo copy$default(com.yunke.module_api.bean.BaiRongBandInfo p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.agentCode;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.type;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.agentCode;
    }

    public final String component2()
    {
        return this.type;
    }

    public final com.yunke.module_api.bean.BaiRongBandInfo copy(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this = new com.yunke.module_api.bean.BaiRongBandInfo;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.BaiRongBandInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.agentCode, ((com.yunke.module_api.bean.BaiRongBandInfo) p5).agentCode)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.module_api.bean.BaiRongBandInfo) p5).type)) {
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

    public final String getAgentCode()
    {
        return this.agentCode;
    }

    public final String getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return (this.type.hashCode() + (this.agentCode.hashCode() * 31));
    }

    public String toString()
    {
        return s12.k("BaiRongBandInfo(agentCode=", this.agentCode, ", type=", this.type, ")");
    }
}
