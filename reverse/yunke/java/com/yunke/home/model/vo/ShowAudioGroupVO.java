package com.yunke.home.model.vo;
public final class ShowAudioGroupVO {
    private final java.util.List audios;
    private final int count;
    private final int duration;
    private final String name;

    public ShowAudioGroupVO(String p2, int p3, int p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "audios");
        this.name = p2;
        this.count = p3;
        this.duration = p4;
        this.audios = p5;
        return;
    }

    public static synthetic com.yunke.home.model.vo.ShowAudioGroupVO copy$default(com.yunke.home.model.vo.ShowAudioGroupVO p0, String p1, int p2, int p3, java.util.List p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.count;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.duration;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.audios;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.name;
    }

    public final int component2()
    {
        return this.count;
    }

    public final int component3()
    {
        return this.duration;
    }

    public final java.util.List component4()
    {
        return this.audios;
    }

    public final com.yunke.home.model.vo.ShowAudioGroupVO copy(String p1, int p2, int p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "audios");
        com.yunke.home.model.vo.ShowAudioGroupVO v0_2 = new com.yunke.home.model.vo.ShowAudioGroupVO;
        v0_2(p1, p2, p3, p4);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.ShowAudioGroupVO)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.vo.ShowAudioGroupVO) p5).name)) {
                    if (this.count == ((com.yunke.home.model.vo.ShowAudioGroupVO) p5).count) {
                        if (this.duration == ((com.yunke.home.model.vo.ShowAudioGroupVO) p5).duration) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.audios, ((com.yunke.home.model.vo.ShowAudioGroupVO) p5).audios)) {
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

    public final java.util.List getAudios()
    {
        return this.audios;
    }

    public final int getCount()
    {
        return this.count;
    }

    public final int getDuration()
    {
        return this.duration;
    }

    public final String getName()
    {
        return this.name;
    }

    public int hashCode()
    {
        return ((((((this.name.hashCode() * 31) + Integer.hashCode(this.count)) * 31) + Integer.hashCode(this.duration)) * 31) + this.audios.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.name;
        int v1 = this.count;
        int v2 = this.duration;
        String v5_3 = this.audios;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("ShowAudioGroupVO(name=");
        v3_1.append(v0_0);
        v3_1.append(", count=");
        v3_1.append(v1);
        v3_1.append(", duration=");
        v3_1.append(v2);
        v3_1.append(", audios=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
