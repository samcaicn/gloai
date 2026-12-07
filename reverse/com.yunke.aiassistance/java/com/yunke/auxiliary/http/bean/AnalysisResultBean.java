package com.yunke.auxiliary.http.bean;
public final class AnalysisResultBean implements java.io.Serializable {
    private final String callSummary;
    private final java.util.List callTips;
    private final String customerGroups;
    private final String nextFollowUpAction;
    private final String nextFollowUpTime;
    private final String salesProgresses;

    public AnalysisResultBean(java.util.List p1, String p2, String p3, String p4, String p5, String p6)
    {
        this.callTips = p1;
        this.salesProgresses = p2;
        this.customerGroups = p3;
        this.callSummary = p4;
        this.nextFollowUpAction = p5;
        this.nextFollowUpTime = p6;
        return;
    }

    public static synthetic com.yunke.auxiliary.http.bean.AnalysisResultBean copy$default(com.yunke.auxiliary.http.bean.AnalysisResultBean p0, java.util.List p1, String p2, String p3, String p4, String p5, String p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.callTips;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.salesProgresses;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.customerGroups;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.callSummary;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.nextFollowUpAction;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.nextFollowUpTime;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final java.util.List component1()
    {
        return this.callTips;
    }

    public final String component2()
    {
        return this.salesProgresses;
    }

    public final String component3()
    {
        return this.customerGroups;
    }

    public final String component4()
    {
        return this.callSummary;
    }

    public final String component5()
    {
        return this.nextFollowUpAction;
    }

    public final String component6()
    {
        return this.nextFollowUpTime;
    }

    public final com.yunke.auxiliary.http.bean.AnalysisResultBean copy(java.util.List p8, String p9, String p10, String p11, String p12, String p13)
    {
        return new com.yunke.auxiliary.http.bean.AnalysisResultBean(p8, p9, p10, p11, p12, p13);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.auxiliary.http.bean.AnalysisResultBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.callTips, ((com.yunke.auxiliary.http.bean.AnalysisResultBean) p5).callTips)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.salesProgresses, ((com.yunke.auxiliary.http.bean.AnalysisResultBean) p5).salesProgresses)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerGroups, ((com.yunke.auxiliary.http.bean.AnalysisResultBean) p5).customerGroups)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.callSummary, ((com.yunke.auxiliary.http.bean.AnalysisResultBean) p5).callSummary)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.nextFollowUpAction, ((com.yunke.auxiliary.http.bean.AnalysisResultBean) p5).nextFollowUpAction)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.nextFollowUpTime, ((com.yunke.auxiliary.http.bean.AnalysisResultBean) p5).nextFollowUpTime)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getCallSummary()
    {
        return this.callSummary;
    }

    public final java.util.List getCallTips()
    {
        return this.callTips;
    }

    public final String getCustomerGroups()
    {
        return this.customerGroups;
    }

    public final String getNextFollowUpAction()
    {
        return this.nextFollowUpAction;
    }

    public final String getNextFollowUpTime()
    {
        return this.nextFollowUpTime;
    }

    public final String getSalesProgresses()
    {
        return this.salesProgresses;
    }

    public int hashCode()
    {
        int v0_10;
        int v0_0 = this.callTips;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_10 = v0_0.hashCode();
        } else {
            v0_10 = 0;
        }
        String v2_0;
        int v0_11 = (v0_10 * 31);
        String v2_8 = this.salesProgresses;
        if (v2_8 != null) {
            v2_0 = v2_8.hashCode();
        } else {
            v2_0 = 0;
        }
        String v2_2;
        int v0_2 = ((v0_11 + v2_0) * 31);
        String v2_1 = this.customerGroups;
        if (v2_1 != null) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        String v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        String v2_3 = this.callSummary;
        if (v2_3 != null) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        String v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        String v2_5 = this.nextFollowUpAction;
        if (v2_5 != null) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v0_8 = ((v0_6 + v2_6) * 31);
        String v2_7 = this.nextFollowUpTime;
        if (v2_7 != null) {
            v1 = v2_7.hashCode();
        }
        return (v0_8 + v1);
    }

    public String toString()
    {
        return new StringBuilder("AnalysisResultBean(callTips=").append(this.callTips).append(", salesProgresses=").append(this.salesProgresses).append(", customerGroups=").append(this.customerGroups).append(", callSummary=").append(this.callSummary).append(", nextFollowUpAction=").append(this.nextFollowUpAction).append(", nextFollowUpTime=").append(this.nextFollowUpTime).append(")").toString();
    }
}
