package com.yunke.module_api.bean;
public final class CallProxyTwoWayCallOutData implements java.io.Serializable {
    private final String bindNum;
    private final String recordFrom;
    private final String sessionId;
    private final String xnum;

    public CallProxyTwoWayCallOutData()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public CallProxyTwoWayCallOutData(String p1, String p2, String p3, String p4)
    {
        this.sessionId = p1;
        this.bindNum = p2;
        this.xnum = p3;
        this.recordFrom = p4;
        return;
    }

    public synthetic CallProxyTwoWayCallOutData(String p2, String p3, String p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.module_api.bean.CallProxyTwoWayCallOutData copy$default(com.yunke.module_api.bean.CallProxyTwoWayCallOutData p0, String p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.sessionId;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.bindNum;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.xnum;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.recordFrom;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.sessionId;
    }

    public final String component2()
    {
        return this.bindNum;
    }

    public final String component3()
    {
        return this.xnum;
    }

    public final String component4()
    {
        return this.recordFrom;
    }

    public final com.yunke.module_api.bean.CallProxyTwoWayCallOutData copy(String p1, String p2, String p3, String p4)
    {
        this = new com.yunke.module_api.bean.CallProxyTwoWayCallOutData;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.CallProxyTwoWayCallOutData)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.sessionId, ((com.yunke.module_api.bean.CallProxyTwoWayCallOutData) p5).sessionId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.bindNum, ((com.yunke.module_api.bean.CallProxyTwoWayCallOutData) p5).bindNum)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.xnum, ((com.yunke.module_api.bean.CallProxyTwoWayCallOutData) p5).xnum)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.recordFrom, ((com.yunke.module_api.bean.CallProxyTwoWayCallOutData) p5).recordFrom)) {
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

    public final String getBindNum()
    {
        return this.bindNum;
    }

    public final String getRecordFrom()
    {
        return this.recordFrom;
    }

    public final String getSessionId()
    {
        return this.sessionId;
    }

    public final String getXnum()
    {
        return this.xnum;
    }

    public int hashCode()
    {
        int v0_6;
        int v0_0 = this.sessionId;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        int v2_0;
        int v0_7 = (v0_6 * 31);
        int v2_3 = this.bindNum;
        if (v2_3 != 0) {
            v2_0 = v2_3.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_7 + v2_0) * 31);
        int v2_1 = this.xnum;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v0_4 = ((v0_2 + v2_2) * 31);
        String v3_1 = this.recordFrom;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_4 + v1);
    }

    public String toString()
    {
        return s12.l(qq0.m("CallProxyTwoWayCallOutData(sessionId=", this.sessionId, ", bindNum=", this.bindNum, ", xnum="), this.xnum, ", recordFrom=", this.recordFrom, ")");
    }
}
