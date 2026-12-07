package com.yunke.module_auxiliary.http.bean;
public final class AnalysisResultBean implements java.io.Serializable {
    private final String lead_nickname;
    private final String next_follow_up_plan;
    private final String next_follow_up_time;

    public AnalysisResultBean(String p1, String p2, String p3)
    {
        this.lead_nickname = p1;
        this.next_follow_up_time = p2;
        this.next_follow_up_plan = p3;
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.AnalysisResultBean copy$default(com.yunke.module_auxiliary.http.bean.AnalysisResultBean p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.lead_nickname;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.next_follow_up_time;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.next_follow_up_plan;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.lead_nickname;
    }

    public final String component2()
    {
        return this.next_follow_up_time;
    }

    public final String component3()
    {
        return this.next_follow_up_plan;
    }

    public final com.yunke.module_auxiliary.http.bean.AnalysisResultBean copy(String p2, String p3, String p4)
    {
        return new com.yunke.module_auxiliary.http.bean.AnalysisResultBean(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.http.bean.AnalysisResultBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.lead_nickname, ((com.yunke.module_auxiliary.http.bean.AnalysisResultBean) p5).lead_nickname)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.next_follow_up_time, ((com.yunke.module_auxiliary.http.bean.AnalysisResultBean) p5).next_follow_up_time)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.next_follow_up_plan, ((com.yunke.module_auxiliary.http.bean.AnalysisResultBean) p5).next_follow_up_plan)) {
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

    public final String getLead_nickname()
    {
        return this.lead_nickname;
    }

    public final String getNext_follow_up_plan()
    {
        return this.next_follow_up_plan;
    }

    public final String getNext_follow_up_time()
    {
        return this.next_follow_up_time;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.lead_nickname;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        String v2_0;
        int v0_5 = (v0_4 * 31);
        String v2_2 = this.next_follow_up_time;
        if (v2_2 != null) {
            v2_0 = v2_2.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_5 + v2_0) * 31);
        String v2_1 = this.next_follow_up_plan;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public String toString()
    {
        return g.q(androidx.constraintlayout.core.motion.utils.a.u("AnalysisResultBean(lead_nickname=", this.lead_nickname, ", next_follow_up_time=", this.next_follow_up_time, ", next_follow_up_plan="), this.next_follow_up_plan, ")");
    }
}
