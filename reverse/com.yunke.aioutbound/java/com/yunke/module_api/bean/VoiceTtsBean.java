package com.yunke.module_api.bean;
public final class VoiceTtsBean implements java.io.Serializable {
    private final Long duration;
    private final String voiceBase64;
    private final String voiceUrl;

    public VoiceTtsBean(String p1, Long p2, String p3)
    {
        p1.getClass();
        this.voiceBase64 = p1;
        this.duration = p2;
        this.voiceUrl = p3;
        return;
    }

    public static synthetic com.yunke.module_api.bean.VoiceTtsBean copy$default(com.yunke.module_api.bean.VoiceTtsBean p0, String p1, Long p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.voiceBase64;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.duration;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.voiceUrl;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.voiceBase64;
    }

    public final Long component2()
    {
        return this.duration;
    }

    public final String component3()
    {
        return this.voiceUrl;
    }

    public final com.yunke.module_api.bean.VoiceTtsBean copy(String p1, Long p2, String p3)
    {
        p1.getClass();
        this = new com.yunke.module_api.bean.VoiceTtsBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.VoiceTtsBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceBase64, ((com.yunke.module_api.bean.VoiceTtsBean) p5).voiceBase64)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.duration, ((com.yunke.module_api.bean.VoiceTtsBean) p5).duration)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceUrl, ((com.yunke.module_api.bean.VoiceTtsBean) p5).voiceUrl)) {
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
            return 1;
        }
    }

    public final Long getDuration()
    {
        return this.duration;
    }

    public final String getVoiceBase64()
    {
        return this.voiceBase64;
    }

    public final String getVoiceUrl()
    {
        return this.voiceUrl;
    }

    public int hashCode()
    {
        int v1_1;
        int v0_5 = (this.voiceBase64.hashCode() * 31);
        int v1_0 = this.duration;
        int v2 = 0;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        int v0_2 = ((v0_5 + v1_1) * 31);
        String v3_1 = this.voiceUrl;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_2 + v2);
    }

    public String toString()
    {
        String v0_0 = this.voiceBase64;
        Long v1 = this.duration;
        String v4_2 = this.voiceUrl;
        StringBuilder v2_1 = new StringBuilder("VoiceTtsBean(voiceBase64=");
        v2_1.append(v0_0);
        v2_1.append(", duration=");
        v2_1.append(v1);
        v2_1.append(", voiceUrl=");
        return ee.k(v2_1, v4_2, ")");
    }
}
