package com.yunke.module_api.bean;
public final class VoiceConfigBean implements java.io.Serializable {
    private String provider;
    private float speechRate;
    private String speechStyle;
    private String targetModel;
    private String toneStyle;
    private String voiceId;
    private String voiceKey;
    private String voiceName;

    public VoiceConfigBean(String p1, String p2, String p3, String p4, String p5, String p6, String p7, float p8)
    {
        p2.getClass();
        p3.getClass();
        this.provider = p1;
        this.voiceId = p2;
        this.voiceName = p3;
        this.targetModel = p4;
        this.voiceKey = p5;
        this.speechStyle = p6;
        this.toneStyle = p7;
        this.speechRate = p8;
        return;
    }

    public synthetic VoiceConfigBean(String p11, String p12, String p13, String p14, String p15, String p16, String p17, float p18, int p19, kotlin.jvm.internal.DefaultConstructorMarker p20)
    {
        float v9;
        if ((p19 & 128) == 0) {
            v9 = p18;
        } else {
            v9 = 1065353216;
        }
        this(p11, p12, p13, p14, p15, p16, p17, v9);
        return;
    }

    public static synthetic com.yunke.module_api.bean.VoiceConfigBean copy$default(com.yunke.module_api.bean.VoiceConfigBean p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, float p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.provider;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.voiceId;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.voiceName;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.targetModel;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.voiceKey;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.speechStyle;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.toneStyle;
        }
        if ((p9 & 128) != 0) {
            p8 = p0.speechRate;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public final String component1()
    {
        return this.provider;
    }

    public final String component2()
    {
        return this.voiceId;
    }

    public final String component3()
    {
        return this.voiceName;
    }

    public final String component4()
    {
        return this.targetModel;
    }

    public final String component5()
    {
        return this.voiceKey;
    }

    public final String component6()
    {
        return this.speechStyle;
    }

    public final String component7()
    {
        return this.toneStyle;
    }

    public final float component8()
    {
        return this.speechRate;
    }

    public final com.yunke.module_api.bean.VoiceConfigBean copy(String p1, String p2, String p3, String p4, String p5, String p6, String p7, float p8)
    {
        p2.getClass();
        p3.getClass();
        return new com.yunke.module_api.bean.VoiceConfigBean(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.VoiceConfigBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.provider, ((com.yunke.module_api.bean.VoiceConfigBean) p5).provider)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceId, ((com.yunke.module_api.bean.VoiceConfigBean) p5).voiceId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceName, ((com.yunke.module_api.bean.VoiceConfigBean) p5).voiceName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.targetModel, ((com.yunke.module_api.bean.VoiceConfigBean) p5).targetModel)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceKey, ((com.yunke.module_api.bean.VoiceConfigBean) p5).voiceKey)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.speechStyle, ((com.yunke.module_api.bean.VoiceConfigBean) p5).speechStyle)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.toneStyle, ((com.yunke.module_api.bean.VoiceConfigBean) p5).toneStyle)) {
                                            if (Float.compare(this.speechRate, ((com.yunke.module_api.bean.VoiceConfigBean) p5).speechRate) == 0) {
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
            return 1;
        }
    }

    public final String getProvider()
    {
        return this.provider;
    }

    public final float getSpeechRate()
    {
        return this.speechRate;
    }

    public final String getSpeechStyle()
    {
        return this.speechStyle;
    }

    public final String getTargetModel()
    {
        return this.targetModel;
    }

    public final String getToneStyle()
    {
        return this.toneStyle;
    }

    public final String getVoiceId()
    {
        return this.voiceId;
    }

    public final String getVoiceKey()
    {
        return this.voiceKey;
    }

    public final String getVoiceName()
    {
        return this.voiceName;
    }

    public int hashCode()
    {
        int v0_10;
        int v0_0 = this.provider;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_10 = v0_0.hashCode();
        } else {
            v0_10 = 0;
        }
        String v3_2;
        int v0_2 = ax3.b(ax3.b((v0_10 * 31), 31, this.voiceId), 31, this.voiceName);
        String v3_1 = this.targetModel;
        if (v3_1 != null) {
            v3_2 = v3_1.hashCode();
        } else {
            v3_2 = 0;
        }
        String v3_4;
        int v0_4 = ((v0_2 + v3_2) * 31);
        String v3_3 = this.voiceKey;
        if (v3_3 != null) {
            v3_4 = v3_3.hashCode();
        } else {
            v3_4 = 0;
        }
        String v3_6;
        int v0_6 = ((v0_4 + v3_4) * 31);
        String v3_5 = this.speechStyle;
        if (v3_5 != null) {
            v3_6 = v3_5.hashCode();
        } else {
            v3_6 = 0;
        }
        int v0_8 = ((v0_6 + v3_6) * 31);
        String v3_7 = this.toneStyle;
        if (v3_7 != null) {
            v1 = v3_7.hashCode();
        }
        return (Float.hashCode(this.speechRate) + ((v0_8 + v1) * 31));
    }

    public final void setProvider(String p1)
    {
        this.provider = p1;
        return;
    }

    public final void setSpeechRate(float p1)
    {
        this.speechRate = p1;
        return;
    }

    public final void setSpeechStyle(String p1)
    {
        this.speechStyle = p1;
        return;
    }

    public final void setTargetModel(String p1)
    {
        this.targetModel = p1;
        return;
    }

    public final void setToneStyle(String p1)
    {
        this.toneStyle = p1;
        return;
    }

    public final void setVoiceId(String p1)
    {
        p1.getClass();
        this.voiceId = p1;
        return;
    }

    public final void setVoiceKey(String p1)
    {
        this.voiceKey = p1;
        return;
    }

    public final void setVoiceName(String p1)
    {
        p1.getClass();
        this.voiceName = p1;
        return;
    }

    public String toString()
    {
        String v2_1 = this.voiceName;
        String v3 = this.targetModel;
        String v4 = this.voiceKey;
        String v5 = this.speechStyle;
        String v6 = this.toneStyle;
        String v10_3 = this.speechRate;
        StringBuilder v0_1 = qq0.m("VoiceConfigBean(provider=", this.provider, ", voiceId=", this.voiceId, ", voiceName=");
        qq0.x(v0_1, v2_1, ", targetModel=", v3, ", voiceKey=");
        qq0.x(v0_1, v4, ", speechStyle=", v5, ", toneStyle=");
        v0_1.append(v6);
        v0_1.append(", speechRate=");
        v0_1.append(v10_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}
