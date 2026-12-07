package com.yunke.home.model.vo;
public final class AudioVO {
    private final com.yunke.home.model.response.AudioLibrary audio;
    private boolean isPlaying;
    private int playDuration;

    public AudioVO(com.yunke.home.model.response.AudioLibrary p2, int p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "audio");
        this.audio = p2;
        this.playDuration = p3;
        this.isPlaying = p4;
        return;
    }

    public synthetic AudioVO(com.yunke.home.model.response.AudioLibrary p2, int p3, boolean p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.home.model.vo.AudioVO copy$default(com.yunke.home.model.vo.AudioVO p0, com.yunke.home.model.response.AudioLibrary p1, int p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.audio;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.playDuration;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.isPlaying;
        }
        return p0.copy(p1, p2, p3);
    }

    public final com.yunke.home.model.response.AudioLibrary component1()
    {
        return this.audio;
    }

    public final int component2()
    {
        return this.playDuration;
    }

    public final boolean component3()
    {
        return this.isPlaying;
    }

    public final com.yunke.home.model.vo.AudioVO copy(com.yunke.home.model.response.AudioLibrary p1, int p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "audio");
        com.yunke.home.model.vo.AudioVO v0_1 = new com.yunke.home.model.vo.AudioVO;
        v0_1(p1, p2, p3);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.AudioVO)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.audio, ((com.yunke.home.model.vo.AudioVO) p5).audio)) {
                    if (this.playDuration == ((com.yunke.home.model.vo.AudioVO) p5).playDuration) {
                        if (this.isPlaying == ((com.yunke.home.model.vo.AudioVO) p5).isPlaying) {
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

    public final com.yunke.home.model.response.AudioLibrary getAudio()
    {
        return this.audio;
    }

    public final int getPlayDuration()
    {
        return this.playDuration;
    }

    public int hashCode()
    {
        return ((((this.audio.hashCode() * 31) + Integer.hashCode(this.playDuration)) * 31) + Boolean.hashCode(this.isPlaying));
    }

    public final boolean isPlaying()
    {
        return this.isPlaying;
    }

    public final void setPlayDuration(int p1)
    {
        this.playDuration = p1;
        return;
    }

    public final void setPlaying(boolean p1)
    {
        this.isPlaying = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.audio;
        int v1 = this.playDuration;
        String v4_3 = this.isPlaying;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("AudioVO(audio=");
        v2_1.append(v0_0);
        v2_1.append(", playDuration=");
        v2_1.append(v1);
        v2_1.append(", isPlaying=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
