package com.yunke.home.model.vo;
public final class ShowVideoGroupVO {
    private final int count;
    private final int duration;
    private final String name;
    private final java.util.List videos;

    public ShowVideoGroupVO(String p2, int p3, int p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "videos");
        this.name = p2;
        this.count = p3;
        this.duration = p4;
        this.videos = p5;
        return;
    }

    public static synthetic com.yunke.home.model.vo.ShowVideoGroupVO copy$default(com.yunke.home.model.vo.ShowVideoGroupVO p0, String p1, int p2, int p3, java.util.List p4, int p5, Object p6)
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
            p4 = p0.videos;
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
        return this.videos;
    }

    public final com.yunke.home.model.vo.ShowVideoGroupVO copy(String p1, int p2, int p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "videos");
        com.yunke.home.model.vo.ShowVideoGroupVO v0_2 = new com.yunke.home.model.vo.ShowVideoGroupVO;
        v0_2(p1, p2, p3, p4);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.ShowVideoGroupVO)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.vo.ShowVideoGroupVO) p5).name)) {
                    if (this.count == ((com.yunke.home.model.vo.ShowVideoGroupVO) p5).count) {
                        if (this.duration == ((com.yunke.home.model.vo.ShowVideoGroupVO) p5).duration) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.videos, ((com.yunke.home.model.vo.ShowVideoGroupVO) p5).videos)) {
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

    public final java.util.List getVideos()
    {
        return this.videos;
    }

    public int hashCode()
    {
        return ((((((this.name.hashCode() * 31) + Integer.hashCode(this.count)) * 31) + Integer.hashCode(this.duration)) * 31) + this.videos.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.name;
        int v1 = this.count;
        int v2 = this.duration;
        String v5_3 = this.videos;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("ShowVideoGroupVO(name=");
        v3_1.append(v0_0);
        v3_1.append(", count=");
        v3_1.append(v1);
        v3_1.append(", duration=");
        v3_1.append(v2);
        v3_1.append(", videos=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
