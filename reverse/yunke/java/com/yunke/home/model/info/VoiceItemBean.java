package com.yunke.home.model.info;
public final class VoiceItemBean {
    private boolean isPlay;
    private String name;
    private int process;
    private int time;
    private String url;

    public VoiceItemBean()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public VoiceItemBean(String p2, int p3, String p4, int p5, boolean p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "url");
        this.name = p2;
        this.time = p3;
        this.url = p4;
        this.process = p5;
        this.isPlay = p6;
        return;
    }

    public synthetic VoiceItemBean(String p3, int p4, String p5, int p6, boolean p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p3 = "";
        }
        if ((p8 & 2) != 0) {
            p4 = 0;
        }
        if ((p8 & 4) != 0) {
            p5 = "";
        }
        if ((p8 & 8) != 0) {
            p6 = 0;
        }
        if ((p8 & 16) != 0) {
            p7 = 0;
        }
        this(p3, p4, p5, p6, p7);
        return;
    }

    public static synthetic com.yunke.home.model.info.VoiceItemBean copy$default(com.yunke.home.model.info.VoiceItemBean p0, String p1, int p2, String p3, int p4, boolean p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.time;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.url;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.process;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.isPlay;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.name;
    }

    public final int component2()
    {
        return this.time;
    }

    public final String component3()
    {
        return this.url;
    }

    public final int component4()
    {
        return this.process;
    }

    public final boolean component5()
    {
        return this.isPlay;
    }

    public final com.yunke.home.model.info.VoiceItemBean copy(String p7, int p8, String p9, int p10, boolean p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "url");
        return new com.yunke.home.model.info.VoiceItemBean(p7, p8, p9, p10, p11);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.info.VoiceItemBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.info.VoiceItemBean) p5).name)) {
                    if (this.time == ((com.yunke.home.model.info.VoiceItemBean) p5).time) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.home.model.info.VoiceItemBean) p5).url)) {
                            if (this.process == ((com.yunke.home.model.info.VoiceItemBean) p5).process) {
                                if (this.isPlay == ((com.yunke.home.model.info.VoiceItemBean) p5).isPlay) {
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
            return 1;
        }
    }

    public final String getName()
    {
        return this.name;
    }

    public final int getProcess()
    {
        return this.process;
    }

    public final int getTime()
    {
        return this.time;
    }

    public final String getUrl()
    {
        return this.url;
    }

    public int hashCode()
    {
        return ((((((((this.name.hashCode() * 31) + Integer.hashCode(this.time)) * 31) + this.url.hashCode()) * 31) + Integer.hashCode(this.process)) * 31) + Boolean.hashCode(this.isPlay));
    }

    public final boolean isPlay()
    {
        return this.isPlay;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setPlay(boolean p1)
    {
        this.isPlay = p1;
        return;
    }

    public final void setProcess(int p1)
    {
        this.process = p1;
        return;
    }

    public final void setTime(int p1)
    {
        this.time = p1;
        return;
    }

    public final void setUrl(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.url = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.name;
        int v1 = this.time;
        String v2 = this.url;
        int v3 = this.process;
        String v6_3 = this.isPlay;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("VoiceItemBean(name=");
        v4_1.append(v0_0);
        v4_1.append(", time=");
        v4_1.append(v1);
        v4_1.append(", url=");
        v4_1.append(v2);
        v4_1.append(", process=");
        v4_1.append(v3);
        v4_1.append(", isPlay=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
