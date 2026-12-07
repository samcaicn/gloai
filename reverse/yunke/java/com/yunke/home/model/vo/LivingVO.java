package com.yunke.home.model.vo;
public final class LivingVO {
    private final com.yunke.api.live.model.LiveInfo liveInfo;
    private final String liveTime;

    public LivingVO(com.yunke.api.live.model.LiveInfo p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "liveTime");
        this.liveInfo = p2;
        this.liveTime = p3;
        return;
    }

    public static synthetic com.yunke.home.model.vo.LivingVO copy$default(com.yunke.home.model.vo.LivingVO p0, com.yunke.api.live.model.LiveInfo p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.liveInfo;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.liveTime;
        }
        return p0.copy(p1, p2);
    }

    public final com.yunke.api.live.model.LiveInfo component1()
    {
        return this.liveInfo;
    }

    public final String component2()
    {
        return this.liveTime;
    }

    public final com.yunke.home.model.vo.LivingVO copy(com.yunke.api.live.model.LiveInfo p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "liveInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveTime");
        com.yunke.home.model.vo.LivingVO v0_2 = new com.yunke.home.model.vo.LivingVO;
        v0_2(p1, p2);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.LivingVO)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.liveInfo, ((com.yunke.home.model.vo.LivingVO) p5).liveInfo)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.liveTime, ((com.yunke.home.model.vo.LivingVO) p5).liveTime)) {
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

    public final com.yunke.api.live.model.LiveInfo getLiveInfo()
    {
        return this.liveInfo;
    }

    public final String getLiveTime()
    {
        return this.liveTime;
    }

    public int hashCode()
    {
        return ((this.liveInfo.hashCode() * 31) + this.liveTime.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.liveInfo;
        String v3_1 = this.liveTime;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("LivingVO(liveInfo=");
        v1_1.append(v0_0);
        v1_1.append(", liveTime=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
