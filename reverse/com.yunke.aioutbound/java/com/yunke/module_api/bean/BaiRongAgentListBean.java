package com.yunke.module_api.bean;
public final class BaiRongAgentListBean {
    private final java.util.List inbound;
    private final java.util.List outbound;

    public BaiRongAgentListBean(java.util.List p1, java.util.List p2)
    {
        this.outbound = p1;
        this.inbound = p2;
        return;
    }

    public static synthetic com.yunke.module_api.bean.BaiRongAgentListBean copy$default(com.yunke.module_api.bean.BaiRongAgentListBean p0, java.util.List p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.outbound;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.inbound;
        }
        return p0.copy(p1, p2);
    }

    public final java.util.List component1()
    {
        return this.outbound;
    }

    public final java.util.List component2()
    {
        return this.inbound;
    }

    public final com.yunke.module_api.bean.BaiRongAgentListBean copy(java.util.List p1, java.util.List p2)
    {
        this = new com.yunke.module_api.bean.BaiRongAgentListBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.BaiRongAgentListBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.outbound, ((com.yunke.module_api.bean.BaiRongAgentListBean) p5).outbound)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.inbound, ((com.yunke.module_api.bean.BaiRongAgentListBean) p5).inbound)) {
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

    public final java.util.List getInbound()
    {
        return this.inbound;
    }

    public final java.util.List getOutbound()
    {
        return this.outbound;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.outbound;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        java.util.List v2_1 = this.inbound;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        String v0_0 = this.outbound;
        String v3_1 = this.inbound;
        StringBuilder v1_1 = new StringBuilder("BaiRongAgentListBean(outbound=");
        v1_1.append(v0_0);
        v1_1.append(", inbound=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
