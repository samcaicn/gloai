package com.yunke.home.model.info;
public final class VideoMediaFormat {
    private final int channelCount;
    private final int height;
    private final int rotate;
    private final int sampleRage;
    private final int width;

    public VideoMediaFormat(int p1, int p2, int p3, int p4, int p5)
    {
        this.height = p1;
        this.width = p2;
        this.sampleRage = p3;
        this.channelCount = p4;
        this.rotate = p5;
        return;
    }

    public static synthetic com.yunke.home.model.info.VideoMediaFormat copy$default(com.yunke.home.model.info.VideoMediaFormat p0, int p1, int p2, int p3, int p4, int p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.height;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.width;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.sampleRage;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.channelCount;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.rotate;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final int component1()
    {
        return this.height;
    }

    public final int component2()
    {
        return this.width;
    }

    public final int component3()
    {
        return this.sampleRage;
    }

    public final int component4()
    {
        return this.channelCount;
    }

    public final int component5()
    {
        return this.rotate;
    }

    public final com.yunke.home.model.info.VideoMediaFormat copy(int p1, int p2, int p3, int p4, int p5)
    {
        return new com.yunke.home.model.info.VideoMediaFormat(p1, p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.info.VideoMediaFormat)) {
                if (this.height == ((com.yunke.home.model.info.VideoMediaFormat) p5).height) {
                    if (this.width == ((com.yunke.home.model.info.VideoMediaFormat) p5).width) {
                        if (this.sampleRage == ((com.yunke.home.model.info.VideoMediaFormat) p5).sampleRage) {
                            if (this.channelCount == ((com.yunke.home.model.info.VideoMediaFormat) p5).channelCount) {
                                if (this.rotate == ((com.yunke.home.model.info.VideoMediaFormat) p5).rotate) {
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

    public final int getChannelCount()
    {
        return this.channelCount;
    }

    public final int getHeight()
    {
        return this.height;
    }

    public final int getRotate()
    {
        return this.rotate;
    }

    public final int getSampleRage()
    {
        return this.sampleRage;
    }

    public final int getWidth()
    {
        return this.width;
    }

    public int hashCode()
    {
        return ((((((((Integer.hashCode(this.height) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.sampleRage)) * 31) + Integer.hashCode(this.channelCount)) * 31) + Integer.hashCode(this.rotate));
    }

    public String toString()
    {
        String v0_0 = this.height;
        int v1 = this.width;
        int v2 = this.sampleRage;
        int v3 = this.channelCount;
        String v6_3 = this.rotate;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("VideoMediaFormat(height=");
        v4_1.append(v0_0);
        v4_1.append(", width=");
        v4_1.append(v1);
        v4_1.append(", sampleRage=");
        v4_1.append(v2);
        v4_1.append(", channelCount=");
        v4_1.append(v3);
        v4_1.append(", rotate=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
