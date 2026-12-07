package com.yunke.module_api.bean;
public final class ChatTextBean implements java.io.Serializable {
    private final long beginTime;
    private final int channelId;
    private final long endTime;
    private final String text;

    public ChatTextBean(long p1, long p3, int p5, String p6)
    {
        p6.getClass();
        this.beginTime = p1;
        this.endTime = p3;
        this.channelId = p5;
        this.text = p6;
        return;
    }

    public static synthetic com.yunke.module_api.bean.ChatTextBean copy$default(com.yunke.module_api.bean.ChatTextBean p7, long p8, long p10, int p12, String p13, int p14, Object p15)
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

    public final com.yunke.module_api.bean.ChatTextBean copy(long p1, long p3, int p5, String p6)
    {
        p6.getClass();
        return new com.yunke.module_api.bean.ChatTextBean(p1, p3, p5, p6);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_api.bean.ChatTextBean)) {
                if (this.beginTime == ((com.yunke.module_api.bean.ChatTextBean) p8).beginTime) {
                    if (this.endTime == ((com.yunke.module_api.bean.ChatTextBean) p8).endTime) {
                        if (this.channelId == ((com.yunke.module_api.bean.ChatTextBean) p8).channelId) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.text, ((com.yunke.module_api.bean.ChatTextBean) p8).text)) {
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
        return (this.text.hashCode() + s12.c(this.channelId, ee.b((Long.hashCode(this.beginTime) * 31), 31, this.endTime), 31));
    }

    public String toString()
    {
        String v2_0 = this.endTime;
        int v4 = this.channelId;
        String v7_2 = this.text;
        StringBuilder v0_1 = ec4.f(this.beginTime, "ChatTextBean(beginTime=", ", endTime=");
        v0_1.append(v2_0);
        v0_1.append(", channelId=");
        v0_1.append(v4);
        return ee.l(v0_1, ", text=", v7_2, ")");
    }
}
