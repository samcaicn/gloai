package com.yunke.module_auxiliary.http.bean;
public final class IncomingCallBean implements java.io.Serializable {
    private final java.util.List data;
    private final String hungUpUrl;
    private final java.util.List label;
    private final String leadsId;

    public IncomingCallBean(String p1, java.util.List p2, String p3, java.util.List p4)
    {
        this.hungUpUrl = p1;
        this.data = p2;
        this.leadsId = p3;
        this.label = p4;
        return;
    }

    public synthetic IncomingCallBean(String p2, java.util.List p3, String p4, java.util.List p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.IncomingCallBean copy$default(com.yunke.module_auxiliary.http.bean.IncomingCallBean p0, String p1, java.util.List p2, String p3, java.util.List p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.hungUpUrl;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.data;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.leadsId;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.label;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.hungUpUrl;
    }

    public final java.util.List component2()
    {
        return this.data;
    }

    public final String component3()
    {
        return this.leadsId;
    }

    public final java.util.List component4()
    {
        return this.label;
    }

    public final com.yunke.module_auxiliary.http.bean.IncomingCallBean copy(String p2, java.util.List p3, String p4, java.util.List p5)
    {
        return new com.yunke.module_auxiliary.http.bean.IncomingCallBean(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.http.bean.IncomingCallBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.hungUpUrl, ((com.yunke.module_auxiliary.http.bean.IncomingCallBean) p5).hungUpUrl)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.data, ((com.yunke.module_auxiliary.http.bean.IncomingCallBean) p5).data)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.leadsId, ((com.yunke.module_auxiliary.http.bean.IncomingCallBean) p5).leadsId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.label, ((com.yunke.module_auxiliary.http.bean.IncomingCallBean) p5).label)) {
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

    public final java.util.List getData()
    {
        return this.data;
    }

    public final String getHungUpUrl()
    {
        return this.hungUpUrl;
    }

    public final java.util.List getLabel()
    {
        return this.label;
    }

    public final String getLeadsId()
    {
        return this.leadsId;
    }

    public int hashCode()
    {
        int v0_6;
        int v0_0 = this.hungUpUrl;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        java.util.List v2_0;
        int v0_7 = (v0_6 * 31);
        java.util.List v2_4 = this.data;
        if (v2_4 != null) {
            v2_0 = v2_4.hashCode();
        } else {
            v2_0 = 0;
        }
        java.util.List v2_2;
        int v0_2 = ((v0_7 + v2_0) * 31);
        java.util.List v2_1 = this.leadsId;
        if (v2_1 != null) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v0_4 = ((v0_2 + v2_2) * 31);
        java.util.List v2_3 = this.label;
        if (v2_3 != null) {
            v1 = v2_3.hashCode();
        }
        return (v0_4 + v1);
    }

    public String toString()
    {
        String v0_0 = this.hungUpUrl;
        java.util.List v1 = this.data;
        String v2 = this.leadsId;
        java.util.List v3 = this.label;
        StringBuilder v4_1 = new StringBuilder("IncomingCallBean(hungUpUrl=");
        v4_1.append(v0_0);
        v4_1.append(", data=");
        v4_1.append(v1);
        v4_1.append(", leadsId=");
        v4_1.append(v2);
        v4_1.append(", label=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
