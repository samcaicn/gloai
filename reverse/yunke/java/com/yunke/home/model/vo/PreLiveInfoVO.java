package com.yunke.home.model.vo;
public final class PreLiveInfoVO {
    private final int downloadProgress;
    private final com.yunke.api.live.model.LiveInfo liveInfo;

    public PreLiveInfoVO(com.yunke.api.live.model.LiveInfo p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveInfo");
        this.liveInfo = p2;
        this.downloadProgress = p3;
        return;
    }

    public static synthetic com.yunke.home.model.vo.PreLiveInfoVO copy$default(com.yunke.home.model.vo.PreLiveInfoVO p0, com.yunke.api.live.model.LiveInfo p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.liveInfo;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.downloadProgress;
        }
        return p0.copy(p1, p2);
    }

    public final com.yunke.api.live.model.LiveInfo component1()
    {
        return this.liveInfo;
    }

    public final int component2()
    {
        return this.downloadProgress;
    }

    public final com.yunke.home.model.vo.PreLiveInfoVO copy(com.yunke.api.live.model.LiveInfo p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "liveInfo");
        com.yunke.home.model.vo.PreLiveInfoVO v0_1 = new com.yunke.home.model.vo.PreLiveInfoVO;
        v0_1(p1, p2);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.PreLiveInfoVO)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.liveInfo, ((com.yunke.home.model.vo.PreLiveInfoVO) p5).liveInfo)) {
                    if (this.downloadProgress == ((com.yunke.home.model.vo.PreLiveInfoVO) p5).downloadProgress) {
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

    public final int getDownloadProgress()
    {
        return this.downloadProgress;
    }

    public final com.yunke.api.live.model.LiveInfo getLiveInfo()
    {
        return this.liveInfo;
    }

    public int hashCode()
    {
        return ((this.liveInfo.hashCode() * 31) + Integer.hashCode(this.downloadProgress));
    }

    public String toString()
    {
        String v0_0 = this.liveInfo;
        String v3_1 = this.downloadProgress;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("PreLiveInfoVO(liveInfo=");
        v1_1.append(v0_0);
        v1_1.append(", downloadProgress=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
