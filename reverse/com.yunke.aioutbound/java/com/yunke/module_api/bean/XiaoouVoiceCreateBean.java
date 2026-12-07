package com.yunke.module_api.bean;
public final class XiaoouVoiceCreateBean implements java.io.Serializable {
    private final String provider;
    private final String voiceId;

    public XiaoouVoiceCreateBean()
    {
        this(0, 0, 3, 0);
        return;
    }

    public XiaoouVoiceCreateBean(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this.provider = p1;
        this.voiceId = p2;
        return;
    }

    public synthetic XiaoouVoiceCreateBean(String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = "";
        }
        if ((p4 & 2) != 0) {
            p3 = "";
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.module_api.bean.XiaoouVoiceCreateBean copy$default(com.yunke.module_api.bean.XiaoouVoiceCreateBean p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.provider;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.voiceId;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.provider;
    }

    public final String component2()
    {
        return this.voiceId;
    }

    public final com.yunke.module_api.bean.XiaoouVoiceCreateBean copy(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this = new com.yunke.module_api.bean.XiaoouVoiceCreateBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.XiaoouVoiceCreateBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.provider, ((com.yunke.module_api.bean.XiaoouVoiceCreateBean) p5).provider)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceId, ((com.yunke.module_api.bean.XiaoouVoiceCreateBean) p5).voiceId)) {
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
            return 1;
        }
    }

    public final String getProvider()
    {
        return this.provider;
    }

    public final String getVoiceId()
    {
        return this.voiceId;
    }

    public int hashCode()
    {
        return (this.voiceId.hashCode() + (this.provider.hashCode() * 31));
    }

    public String toString()
    {
        return s12.k("XiaoouVoiceCreateBean(provider=", this.provider, ", voiceId=", this.voiceId, ")");
    }
}
