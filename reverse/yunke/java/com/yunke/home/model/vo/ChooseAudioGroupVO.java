package com.yunke.home.model.vo;
public final class ChooseAudioGroupVO {
    private final java.util.List audios;
    private final int count;
    private final int duration;
    private boolean isChoose;
    private boolean isPlay;
    private final String name;
    private int nowPlayIndex;
    private int order;
    private int playProgress;

    public ChooseAudioGroupVO(boolean p2, boolean p3, int p4, String p5, int p6, int p7, java.util.List p8, int p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "audios");
        this.isChoose = p2;
        this.isPlay = p3;
        this.playProgress = p4;
        this.name = p5;
        this.count = p6;
        this.duration = p7;
        this.audios = p8;
        this.nowPlayIndex = p9;
        this.order = p10;
        return;
    }

    public synthetic ChooseAudioGroupVO(boolean p2, boolean p3, int p4, String p5, int p6, int p7, java.util.List p8, int p9, int p10, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 1) != 0) {
            p2 = 0;
        }
        if ((p11 & 2) != 0) {
            p3 = 0;
        }
        if ((p11 & 4) != 0) {
            p4 = 0;
        }
        if ((p11 & 128) != 0) {
            p9 = 0;
        }
        if ((p11 & 256) != 0) {
            p10 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public static synthetic com.yunke.home.model.vo.ChooseAudioGroupVO copy$default(com.yunke.home.model.vo.ChooseAudioGroupVO p0, boolean p1, boolean p2, int p3, String p4, int p5, int p6, java.util.List p7, int p8, int p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.isChoose;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.isPlay;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.playProgress;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.name;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.count;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.duration;
        }
        if ((p10 & 64) != 0) {
            p7 = p0.audios;
        }
        if ((p10 & 128) != 0) {
            p8 = p0.nowPlayIndex;
        }
        if ((p10 & 256) != 0) {
            p9 = p0.order;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public final boolean component1()
    {
        return this.isChoose;
    }

    public final boolean component2()
    {
        return this.isPlay;
    }

    public final int component3()
    {
        return this.playProgress;
    }

    public final String component4()
    {
        return this.name;
    }

    public final int component5()
    {
        return this.count;
    }

    public final int component6()
    {
        return this.duration;
    }

    public final java.util.List component7()
    {
        return this.audios;
    }

    public final int component8()
    {
        return this.nowPlayIndex;
    }

    public final int component9()
    {
        return this.order;
    }

    public final com.yunke.home.model.vo.ChooseAudioGroupVO copy(boolean p11, boolean p12, int p13, String p14, int p15, int p16, java.util.List p17, int p18, int p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "audios");
        return new com.yunke.home.model.vo.ChooseAudioGroupVO(p11, p12, p13, p14, p15, p16, p17, p18, p19);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.ChooseAudioGroupVO)) {
                if (this.isChoose == ((com.yunke.home.model.vo.ChooseAudioGroupVO) p5).isChoose) {
                    if (this.isPlay == ((com.yunke.home.model.vo.ChooseAudioGroupVO) p5).isPlay) {
                        if (this.playProgress == ((com.yunke.home.model.vo.ChooseAudioGroupVO) p5).playProgress) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.vo.ChooseAudioGroupVO) p5).name)) {
                                if (this.count == ((com.yunke.home.model.vo.ChooseAudioGroupVO) p5).count) {
                                    if (this.duration == ((com.yunke.home.model.vo.ChooseAudioGroupVO) p5).duration) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.audios, ((com.yunke.home.model.vo.ChooseAudioGroupVO) p5).audios)) {
                                            if (this.nowPlayIndex == ((com.yunke.home.model.vo.ChooseAudioGroupVO) p5).nowPlayIndex) {
                                                if (this.order == ((com.yunke.home.model.vo.ChooseAudioGroupVO) p5).order) {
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

    public final int getNowPlayIndex()
    {
        return this.nowPlayIndex;
    }

    public final int getOrder()
    {
        return this.order;
    }

    public final int getPlayProgress()
    {
        return this.playProgress;
    }

    public int hashCode()
    {
        return ((((((((((((((((Boolean.hashCode(this.isChoose) * 31) + Boolean.hashCode(this.isPlay)) * 31) + Integer.hashCode(this.playProgress)) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + Integer.hashCode(this.duration)) * 31) + this.audios.hashCode()) * 31) + Integer.hashCode(this.nowPlayIndex)) * 31) + Integer.hashCode(this.order));
    }

    public final boolean isChoose()
    {
        return this.isChoose;
    }

    public final boolean isPlay()
    {
        return this.isPlay;
    }

    public final void setChoose(boolean p1)
    {
        this.isChoose = p1;
        return;
    }

    public final void setNowPlayIndex(int p1)
    {
        this.nowPlayIndex = p1;
        return;
    }

    public final void setOrder(int p1)
    {
        this.order = p1;
        return;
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
        String v0_0 = this.isChoose;
        boolean v1 = this.isPlay;
        int v2 = this.playProgress;
        String v3 = this.name;
        int v4 = this.count;
        int v5 = this.duration;
        java.util.List v6 = this.audios;
        int v7 = this.nowPlayIndex;
        String v10_3 = this.order;
        StringBuilder v8_0 = new StringBuilder();
        v8_0.append("ChooseAudioGroupVO(isChoose=");
        v8_0.append(v0_0);
        v8_0.append(", isPlay=");
        v8_0.append(v1);
        v8_0.append(", playProgress=");
        v8_0.append(v2);
        v8_0.append(", name=");
        v8_0.append(v3);
        v8_0.append(", count=");
        v8_0.append(v4);
        v8_0.append(", duration=");
        v8_0.append(v5);
        v8_0.append(", audios=");
        v8_0.append(v6);
        v8_0.append(", nowPlayIndex=");
        v8_0.append(v7);
        v8_0.append(", order=");
        v8_0.append(v10_3);
        v8_0.append(")");
        return v8_0.toString();
    }
}
