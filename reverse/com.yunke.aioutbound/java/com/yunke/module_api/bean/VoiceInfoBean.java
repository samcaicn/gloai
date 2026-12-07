package com.yunke.module_api.bean;
public final class VoiceInfoBean implements java.io.Serializable {
    private final Integer availableTrainingTimes;
    private final Integer status;
    private final String trainVersion;
    private final String voiceId;
    private final String voiceName;
    private final Integer voiceType;

    public VoiceInfoBean()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public VoiceInfoBean(String p1, String p2, Integer p3, Integer p4, String p5, Integer p6)
    {
        this.voiceId = p1;
        this.voiceName = p2;
        this.voiceType = p3;
        this.status = p4;
        this.trainVersion = p5;
        this.availableTrainingTimes = p6;
        return;
    }

    public synthetic VoiceInfoBean(String p2, String p3, Integer p4, Integer p5, String p6, Integer p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 0;
        }
        if ((p8 & 2) != 0) {
            p3 = 0;
        }
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        if ((p8 & 32) != 0) {
            p7 = 0;
        }
        this(p2, p3, p4, p5, p6, p7);
        return;
    }

    public static synthetic com.yunke.module_api.bean.VoiceInfoBean copy$default(com.yunke.module_api.bean.VoiceInfoBean p0, String p1, String p2, Integer p3, Integer p4, String p5, Integer p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.voiceId;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.voiceName;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.voiceType;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.status;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.trainVersion;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.availableTrainingTimes;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.voiceId;
    }

    public final String component2()
    {
        return this.voiceName;
    }

    public final Integer component3()
    {
        return this.voiceType;
    }

    public final Integer component4()
    {
        return this.status;
    }

    public final String component5()
    {
        return this.trainVersion;
    }

    public final Integer component6()
    {
        return this.availableTrainingTimes;
    }

    public final com.yunke.module_api.bean.VoiceInfoBean copy(String p1, String p2, Integer p3, Integer p4, String p5, Integer p6)
    {
        return new com.yunke.module_api.bean.VoiceInfoBean(p1, p2, p3, p4, p5, p6);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.VoiceInfoBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceId, ((com.yunke.module_api.bean.VoiceInfoBean) p5).voiceId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceName, ((com.yunke.module_api.bean.VoiceInfoBean) p5).voiceName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceType, ((com.yunke.module_api.bean.VoiceInfoBean) p5).voiceType)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.status, ((com.yunke.module_api.bean.VoiceInfoBean) p5).status)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.trainVersion, ((com.yunke.module_api.bean.VoiceInfoBean) p5).trainVersion)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.availableTrainingTimes, ((com.yunke.module_api.bean.VoiceInfoBean) p5).availableTrainingTimes)) {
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
            return 1;
        }
    }

    public final Integer getAvailableTrainingTimes()
    {
        return this.availableTrainingTimes;
    }

    public final Integer getStatus()
    {
        return this.status;
    }

    public final String getTrainVersion()
    {
        return this.trainVersion;
    }

    public final String getVoiceId()
    {
        return this.voiceId;
    }

    public final String getVoiceName()
    {
        return this.voiceName;
    }

    public final Integer getVoiceType()
    {
        return this.voiceType;
    }

    public int hashCode()
    {
        int v0_10;
        int v0_0 = this.voiceId;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_10 = v0_0.hashCode();
        } else {
            v0_10 = 0;
        }
        int v2_0;
        int v0_11 = (v0_10 * 31);
        int v2_7 = this.voiceName;
        if (v2_7 != 0) {
            v2_0 = v2_7.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_11 + v2_0) * 31);
        int v2_1 = this.voiceType;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.status;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.trainVersion;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v0_8 = ((v0_6 + v2_6) * 31);
        Integer v3_1 = this.availableTrainingTimes;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_8 + v1);
    }

    public String toString()
    {
        Integer v2 = this.voiceType;
        Integer v3 = this.status;
        String v4 = this.trainVersion;
        String v8_3 = this.availableTrainingTimes;
        StringBuilder v0_1 = qq0.m("VoiceInfoBean(voiceId=", this.voiceId, ", voiceName=", this.voiceName, ", voiceType=");
        s12.x(v0_1, v2, ", status=", v3, ", trainVersion=");
        v0_1.append(v4);
        v0_1.append(", availableTrainingTimes=");
        v0_1.append(v8_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}
