package com.yunke.module_api.bean;
public final class BaiRongCallSummary {
    private final boolean analysisCompleted;
    private final String summary;
    private final String wechat;
    private final String wechatIntent;

    public BaiRongCallSummary(String p1, String p2, String p3, boolean p4)
    {
        this.wechatIntent = p1;
        this.summary = p2;
        this.wechat = p3;
        this.analysisCompleted = p4;
        return;
    }

    public static synthetic com.yunke.module_api.bean.BaiRongCallSummary copy$default(com.yunke.module_api.bean.BaiRongCallSummary p0, String p1, String p2, String p3, boolean p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.wechatIntent;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.summary;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.wechat;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.analysisCompleted;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.wechatIntent;
    }

    public final String component2()
    {
        return this.summary;
    }

    public final String component3()
    {
        return this.wechat;
    }

    public final boolean component4()
    {
        return this.analysisCompleted;
    }

    public final com.yunke.module_api.bean.BaiRongCallSummary copy(String p1, String p2, String p3, boolean p4)
    {
        this = new com.yunke.module_api.bean.BaiRongCallSummary;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.BaiRongCallSummary)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.wechatIntent, ((com.yunke.module_api.bean.BaiRongCallSummary) p5).wechatIntent)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.summary, ((com.yunke.module_api.bean.BaiRongCallSummary) p5).summary)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.wechat, ((com.yunke.module_api.bean.BaiRongCallSummary) p5).wechat)) {
                            if (this.analysisCompleted == ((com.yunke.module_api.bean.BaiRongCallSummary) p5).analysisCompleted) {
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

    public final boolean getAnalysisCompleted()
    {
        return this.analysisCompleted;
    }

    public final String getSummary()
    {
        return this.summary;
    }

    public final String getWechat()
    {
        return this.wechat;
    }

    public final String getWechatIntent()
    {
        return this.wechatIntent;
    }

    public int hashCode()
    {
        int v0_5;
        int v0_0 = this.wechatIntent;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_5 = v0_0.hashCode();
        } else {
            v0_5 = 0;
        }
        String v2_0;
        int v0_6 = (v0_5 * 31);
        String v2_2 = this.summary;
        if (v2_2 != null) {
            v2_0 = v2_2.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_6 + v2_0) * 31);
        String v2_1 = this.wechat;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (Boolean.hashCode(this.analysisCompleted) + ((v0_2 + v1) * 31));
    }

    public final String tipSuperNameOne()
    {
        if (this.analysisCompleted) {
            android.content.Context v0_1 = com.yunke.lib_common.BaseApplication.getContext();
            String v3_13 = this.wechatIntent;
            if (v3_13 != null) {
                switch (v3_13.hashCode()) {
                    case 49:
                        if (v3_13.equals("1")) {
                            return v0_1.getString(com.yunke.lib_common.R$string.high_intention);
                        }
                    case 50:
                        if (v3_13.equals("2")) {
                            return v0_1.getString(com.yunke.lib_common.R$string.no_intention);
                        }
                    case 51:
                        if (v3_13.equals("3")) {
                            return v0_1.getString(com.yunke.lib_common.R$string.unclear_intention);
                        }
                    case 52:
                        if (v3_13.equals("4")) {
                            return v0_1.getString(com.yunke.lib_common.R$string.unclear_intention);
                        }
                    default:
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public final com.yunke.module_api.bean.AnalyzeBean toAnalyzeBean()
    {
        if (this.analysisCompleted) {
            return new com.yunke.module_api.bean.AnalyzeBean(this.tipSuperNameOne(), 0, 0, 0, 0, this.summary, 0, 0, this.wechat, 0, 512, 0);
        } else {
            return 0;
        }
    }

    public String toString()
    {
        String v2 = this.wechat;
        String v6_3 = this.analysisCompleted;
        StringBuilder v0_1 = qq0.m("BaiRongCallSummary(wechatIntent=", this.wechatIntent, ", summary=", this.summary, ", wechat=");
        v0_1.append(v2);
        v0_1.append(", analysisCompleted=");
        v0_1.append(v6_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}
