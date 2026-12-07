package com.yunke.home.model.vo;
public final class InteractionVO {
    private final com.yunke.home.model.response.AudioLibrary audioInfo;
    private boolean isPlay;
    private int playProgress;

    public InteractionVO(boolean p2, int p3, com.yunke.home.model.response.AudioLibrary p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "audioInfo");
        this.isPlay = p2;
        this.playProgress = p3;
        this.audioInfo = p4;
        return;
    }

    public synthetic InteractionVO(boolean p2, int p3, com.yunke.home.model.response.AudioLibrary p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.home.model.vo.InteractionVO copy$default(com.yunke.home.model.vo.InteractionVO p0, boolean p1, int p2, com.yunke.home.model.response.AudioLibrary p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.isPlay;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.playProgress;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.audioInfo;
        }
        return p0.copy(p1, p2, p3);
    }

    public final boolean component1()
    {
        return this.isPlay;
    }

    public final int component2()
    {
        return this.playProgress;
    }

    public final com.yunke.home.model.response.AudioLibrary component3()
    {
        return this.audioInfo;
    }

    public final com.yunke.home.model.vo.InteractionVO copy(boolean p1, int p2, com.yunke.home.model.response.AudioLibrary p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "audioInfo");
        com.yunke.home.model.vo.InteractionVO v0_1 = new com.yunke.home.model.vo.InteractionVO;
        v0_1(p1, p2, p3);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.InteractionVO)) {
                if (this.isPlay == ((com.yunke.home.model.vo.InteractionVO) p5).isPlay) {
                    if (this.playProgress == ((com.yunke.home.model.vo.InteractionVO) p5).playProgress) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.audioInfo, ((com.yunke.home.model.vo.InteractionVO) p5).audioInfo)) {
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

    public final com.yunke.home.model.response.AudioLibrary getAudioInfo()
    {
        return this.audioInfo;
    }

    public final int getPlayProgress()
    {
        return this.playProgress;
    }

    public int hashCode()
    {
        return ((((Boolean.hashCode(this.isPlay) * 31) + Integer.hashCode(this.playProgress)) * 31) + this.audioInfo.hashCode());
    }

    public final boolean isPlay()
    {
        return this.isPlay;
    }

    public final void setPlay(boolean p1)
    {
        this.isPlay = p1;
        return;
    }

    public final void setPlayProgress(int p1)
    {
        this.playProgress = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.isPlay;
        int v1 = this.playProgress;
        String v4_3 = this.audioInfo;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("InteractionVO(isPlay=");
        v2_1.append(v0_0);
        v2_1.append(", playProgress=");
        v2_1.append(v1);
        v2_1.append(", audioInfo=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
