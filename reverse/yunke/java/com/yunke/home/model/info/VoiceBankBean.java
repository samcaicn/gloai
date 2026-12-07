package com.yunke.home.model.info;
public final class VoiceBankBean {
    private java.util.List comments;
    private String id;
    private boolean isChoose;
    private boolean isPlay;
    private String name;
    private int nowPlayIndex;
    private java.util.List videos;

    public VoiceBankBean()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public VoiceBankBean(String p2, String p3, java.util.List p4, java.util.List p5, boolean p6, boolean p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "videos");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "comments");
        this.name = p2;
        this.id = p3;
        this.videos = p4;
        this.comments = p5;
        this.isChoose = p6;
        this.isPlay = p7;
        this.nowPlayIndex = p8;
        return;
    }

    public synthetic VoiceBankBean(String p2, String p3, java.util.List p4, java.util.List p5, boolean p6, boolean p7, int p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 1) != 0) {
            p2 = "";
        }
        if ((p9 & 2) != 0) {
            p3 = "";
        }
        if ((p9 & 4) != 0) {
            p4 = new java.util.ArrayList();
        }
        if ((p9 & 8) != 0) {
            p5 = new java.util.ArrayList();
        }
        if ((p9 & 16) != 0) {
            p6 = 0;
        }
        if ((p9 & 32) != 0) {
            p7 = 0;
        }
        if ((p9 & 64) != 0) {
            p8 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public static synthetic com.yunke.home.model.info.VoiceBankBean copy$default(com.yunke.home.model.info.VoiceBankBean p0, String p1, String p2, java.util.List p3, java.util.List p4, boolean p5, boolean p6, int p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.id;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.videos;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.comments;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.isChoose;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.isPlay;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.nowPlayIndex;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.name;
    }

    public final String component2()
    {
        return this.id;
    }

    public final java.util.List component3()
    {
        return this.videos;
    }

    public final java.util.List component4()
    {
        return this.comments;
    }

    public final boolean component5()
    {
        return this.isChoose;
    }

    public final boolean component6()
    {
        return this.isPlay;
    }

    public final int component7()
    {
        return this.nowPlayIndex;
    }

    public final com.yunke.home.model.info.VoiceBankBean copy(String p9, String p10, java.util.List p11, java.util.List p12, boolean p13, boolean p14, int p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "videos");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "comments");
        return new com.yunke.home.model.info.VoiceBankBean(p9, p10, p11, p12, p13, p14, p15);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.info.VoiceBankBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.info.VoiceBankBean) p5).name)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.info.VoiceBankBean) p5).id)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.videos, ((com.yunke.home.model.info.VoiceBankBean) p5).videos)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.comments, ((com.yunke.home.model.info.VoiceBankBean) p5).comments)) {
                                if (this.isChoose == ((com.yunke.home.model.info.VoiceBankBean) p5).isChoose) {
                                    if (this.isPlay == ((com.yunke.home.model.info.VoiceBankBean) p5).isPlay) {
                                        if (this.nowPlayIndex == ((com.yunke.home.model.info.VoiceBankBean) p5).nowPlayIndex) {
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
            return 1;
        }
    }

    public final java.util.List getComments()
    {
        return this.comments;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final int getNowPlayIndex()
    {
        return this.nowPlayIndex;
    }

    public final java.util.List getVideos()
    {
        return this.videos;
    }

    public int hashCode()
    {
        return ((((((((((((this.name.hashCode() * 31) + this.id.hashCode()) * 31) + this.videos.hashCode()) * 31) + this.comments.hashCode()) * 31) + Boolean.hashCode(this.isChoose)) * 31) + Boolean.hashCode(this.isPlay)) * 31) + Integer.hashCode(this.nowPlayIndex));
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

    public final void setComments(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.comments = p2;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setNowPlayIndex(int p1)
    {
        this.nowPlayIndex = p1;
        return;
    }

    public final void setPlay(boolean p1)
    {
        this.isPlay = p1;
        return;
    }

    public final void setVideos(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.videos = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.name;
        String v1 = this.id;
        java.util.List v2 = this.videos;
        java.util.List v3 = this.comments;
        boolean v4 = this.isChoose;
        boolean v5 = this.isPlay;
        String v8_3 = this.nowPlayIndex;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("VoiceBankBean(name=");
        v6_1.append(v0_0);
        v6_1.append(", id=");
        v6_1.append(v1);
        v6_1.append(", videos=");
        v6_1.append(v2);
        v6_1.append(", comments=");
        v6_1.append(v3);
        v6_1.append(", isChoose=");
        v6_1.append(v4);
        v6_1.append(", isPlay=");
        v6_1.append(v5);
        v6_1.append(", nowPlayIndex=");
        v6_1.append(v8_3);
        v6_1.append(")");
        return v6_1.toString();
    }
}
