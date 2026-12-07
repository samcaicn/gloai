package com.yunke.home.model.vo;
public final class ChooseVideoGroupVO {
    private final int count;
    private final int duration;
    private int groupId;
    private boolean isChoose;
    private boolean isPlay;
    private final String name;
    private int nowPlayIndex;
    private int order;
    private final java.util.List videos;

    public ChooseVideoGroupVO(boolean p2, boolean p3, String p4, int p5, int p6, java.util.List p7, int p8, int p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "videos");
        this.isChoose = p2;
        this.isPlay = p3;
        this.name = p4;
        this.count = p5;
        this.duration = p6;
        this.videos = p7;
        this.nowPlayIndex = p8;
        this.order = p9;
        this.groupId = p10;
        return;
    }

    public synthetic ChooseVideoGroupVO(boolean p2, boolean p3, String p4, int p5, int p6, java.util.List p7, int p8, int p9, int p10, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 1) != 0) {
            p2 = 0;
        }
        if ((p11 & 2) != 0) {
            p3 = 0;
        }
        if ((p11 & 64) != 0) {
            p8 = 0;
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

    public static synthetic com.yunke.home.model.vo.ChooseVideoGroupVO copy$default(com.yunke.home.model.vo.ChooseVideoGroupVO p0, boolean p1, boolean p2, String p3, int p4, int p5, java.util.List p6, int p7, int p8, int p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.isChoose;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.isPlay;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.name;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.count;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.duration;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.videos;
        }
        if ((p10 & 64) != 0) {
            p7 = p0.nowPlayIndex;
        }
        if ((p10 & 128) != 0) {
            p8 = p0.order;
        }
        if ((p10 & 256) != 0) {
            p9 = p0.groupId;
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

    public final String component3()
    {
        return this.name;
    }

    public final int component4()
    {
        return this.count;
    }

    public final int component5()
    {
        return this.duration;
    }

    public final java.util.List component6()
    {
        return this.videos;
    }

    public final int component7()
    {
        return this.nowPlayIndex;
    }

    public final int component8()
    {
        return this.order;
    }

    public final int component9()
    {
        return this.groupId;
    }

    public final com.yunke.home.model.vo.ChooseVideoGroupVO copy(boolean p11, boolean p12, String p13, int p14, int p15, java.util.List p16, int p17, int p18, int p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "videos");
        return new com.yunke.home.model.vo.ChooseVideoGroupVO(p11, p12, p13, p14, p15, p16, p17, p18, p19);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.ChooseVideoGroupVO)) {
                if (this.isChoose == ((com.yunke.home.model.vo.ChooseVideoGroupVO) p5).isChoose) {
                    if (this.isPlay == ((com.yunke.home.model.vo.ChooseVideoGroupVO) p5).isPlay) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.vo.ChooseVideoGroupVO) p5).name)) {
                            if (this.count == ((com.yunke.home.model.vo.ChooseVideoGroupVO) p5).count) {
                                if (this.duration == ((com.yunke.home.model.vo.ChooseVideoGroupVO) p5).duration) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.videos, ((com.yunke.home.model.vo.ChooseVideoGroupVO) p5).videos)) {
                                        if (this.nowPlayIndex == ((com.yunke.home.model.vo.ChooseVideoGroupVO) p5).nowPlayIndex) {
                                            if (this.order == ((com.yunke.home.model.vo.ChooseVideoGroupVO) p5).order) {
                                                if (this.groupId == ((com.yunke.home.model.vo.ChooseVideoGroupVO) p5).groupId) {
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

    public final int getCount()
    {
        return this.count;
    }

    public final int getDuration()
    {
        return this.duration;
    }

    public final int getGroupId()
    {
        return this.groupId;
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

    public final java.util.List getVideos()
    {
        return this.videos;
    }

    public int hashCode()
    {
        return ((((((((((((((((Boolean.hashCode(this.isChoose) * 31) + Boolean.hashCode(this.isPlay)) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + Integer.hashCode(this.duration)) * 31) + this.videos.hashCode()) * 31) + Integer.hashCode(this.nowPlayIndex)) * 31) + Integer.hashCode(this.order)) * 31) + Integer.hashCode(this.groupId));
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

    public final void setGroupId(int p1)
    {
        this.groupId = p1;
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

    public String toString()
    {
        String v0_0 = this.isChoose;
        boolean v1 = this.isPlay;
        String v2 = this.name;
        int v3 = this.count;
        int v4 = this.duration;
        java.util.List v5 = this.videos;
        int v6 = this.nowPlayIndex;
        int v7 = this.order;
        String v10_3 = this.groupId;
        StringBuilder v8_0 = new StringBuilder();
        v8_0.append("ChooseVideoGroupVO(isChoose=");
        v8_0.append(v0_0);
        v8_0.append(", isPlay=");
        v8_0.append(v1);
        v8_0.append(", name=");
        v8_0.append(v2);
        v8_0.append(", count=");
        v8_0.append(v3);
        v8_0.append(", duration=");
        v8_0.append(v4);
        v8_0.append(", videos=");
        v8_0.append(v5);
        v8_0.append(", nowPlayIndex=");
        v8_0.append(v6);
        v8_0.append(", order=");
        v8_0.append(v7);
        v8_0.append(", groupId=");
        v8_0.append(v10_3);
        v8_0.append(")");
        return v8_0.toString();
    }
}
