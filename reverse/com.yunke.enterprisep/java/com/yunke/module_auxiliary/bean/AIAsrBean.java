package com.yunke.module_auxiliary.bean;
public final class AIAsrBean implements java.io.Serializable {
    private final long beginTime;
    private final int channelId;
    private final long endTime;
    private final String text;

    public AIAsrBean(long p2, long p4, int p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "text");
        this.beginTime = p2;
        this.endTime = p4;
        this.channelId = p6;
        this.text = p7;
        return;
    }

    public static synthetic com.yunke.module_auxiliary.bean.AIAsrBean copy$default(com.yunke.module_auxiliary.bean.AIAsrBean p7, long p8, long p10, int p12, String p13, int p14, Object p15)
    {
        if ((p14 & 1) != 0) {
            p8 = p7.beginTime;
        }
        if ((p14 & 2) != 0) {
            p10 = p7.endTime;
        }
        if ((p14 & 4) != 0) {
            p12 = p7.channelId;
        }
        if ((p14 & 8) != 0) {
            p13 = p7.text;
        }
        return p7.copy(p8, p10, p12, p13);
    }

    public final long component1()
    {
        return this.beginTime;
    }

    public final long component2()
    {
        return this.endTime;
    }

    public final int component3()
    {
        return this.channelId;
    }

    public final String component4()
    {
        return this.text;
    }

    public final com.yunke.module_auxiliary.bean.AIAsrBean copy(long p9, long p11, int p13, String p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "text");
        com.yunke.module_auxiliary.bean.AIAsrBean v0_1 = new com.yunke.module_auxiliary.bean.AIAsrBean;
        v0_1(p9, p11, p13, p14);
        return v0_1;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_auxiliary.bean.AIAsrBean)) {
                if (this.beginTime == ((com.yunke.module_auxiliary.bean.AIAsrBean) p8).beginTime) {
                    if (this.endTime == ((com.yunke.module_auxiliary.bean.AIAsrBean) p8).endTime) {
                        if (this.channelId == ((com.yunke.module_auxiliary.bean.AIAsrBean) p8).channelId) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.text, ((com.yunke.module_auxiliary.bean.AIAsrBean) p8).text)) {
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

    public final long getBeginTime()
    {
        return this.beginTime;
    }

    public final int getChannelId()
    {
        return this.channelId;
    }

    public final long getEndTime()
    {
        return this.endTime;
    }

    public final String getText()
    {
        return this.text;
    }

    public int hashCode()
    {
        return (this.text.hashCode() + ((Integer.hashCode(this.channelId) + ((Long.hashCode(this.endTime) + (Long.hashCode(this.beginTime) * 31)) * 31)) * 31));
    }

    public String toString()
    {
        String v2_0 = this.endTime;
        int v4 = this.channelId;
        String v5 = this.text;
        String v0_2 = g.u("AIAsrBean(beginTime=", this.beginTime, ", endTime=");
        v0_2.append(v2_0);
        v0_2.append(", channelId=");
        v0_2.append(v4);
        return androidx.constraintlayout.core.motion.utils.a.p(v0_2, ", text=", v5, ")");
    }
}
