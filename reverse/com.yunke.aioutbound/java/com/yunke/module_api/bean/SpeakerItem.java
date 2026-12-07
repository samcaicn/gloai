package com.yunke.module_api.bean;
public final class SpeakerItem implements java.io.Serializable {
    private final String audioText;
    private final String audioUrl;
    private Integer availableTrainingTimes;
    private String iconUrl;
    private boolean isSys;
    private final Boolean pendingClone;
    private String remark;
    private String scVersion;
    private String trainVersion;
    private String voiceId;
    private String voiceKey;
    private String voiceName;
    private final Integer voiceType;
    private String voiceValue;

    public SpeakerItem()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        return;
    }

    public SpeakerItem(String p1, String p2, boolean p3, String p4, String p5, Integer p6, String p7, String p8, String p9, String p10, String p11, Boolean p12)
    {
        ax3.A(p1, p2, p7, p8);
        this.voiceKey = p1;
        this.voiceValue = p2;
        this.isSys = p3;
        this.audioUrl = p4;
        this.audioText = p5;
        this.voiceType = p6;
        this.voiceId = p7;
        this.voiceName = p8;
        this.trainVersion = p9;
        this.iconUrl = p10;
        this.remark = p11;
        this.pendingClone = p12;
        this.scVersion = "2";
        return;
    }

    public synthetic SpeakerItem(String p14, String p15, boolean p16, String p17, String p18, Integer p19, String p20, String p21, String p22, String p23, String p24, Boolean p25, int p26, kotlin.jvm.internal.DefaultConstructorMarker p27)
    {
        String v2 = "";
        if ((p26 & 1) != 0) {
            p14 = "";
        }
        String v1_2;
        if ((p26 & 2) == 0) {
            v1_2 = p15;
        } else {
            v1_2 = "";
        }
        boolean v3_0;
        if ((p26 & 4) == 0) {
            v3_0 = p16;
        } else {
            v3_0 = 1;
        }
        String v4_1;
        if ((p26 & 8) == 0) {
            v4_1 = p17;
        } else {
            v4_1 = 0;
        }
        String v6_1;
        if ((p26 & 16) == 0) {
            v6_1 = p18;
        } else {
            v6_1 = 0;
        }
        Integer v7_1;
        if ((p26 & 32) == 0) {
            v7_1 = p19;
        } else {
            v7_1 = 0;
        }
        String v8_1;
        if ((p26 & 64) == 0) {
            v8_1 = p20;
        } else {
            v8_1 = "";
        }
        String v9_1;
        if ((p26 & 128) == 0) {
            v9_1 = p21;
        } else {
            v9_1 = "";
        }
        String v10_1;
        if ((p26 & 256) == 0) {
            v10_1 = p22;
        } else {
            v10_1 = 0;
        }
        String v11_1;
        if ((p26 & 512) == 0) {
            v11_1 = p23;
        } else {
            v11_1 = "";
        }
        if ((p26 & 1024) == 0) {
            v2 = p24;
        }
        Boolean v26_1;
        if ((p26 & 2048) == 0) {
            v26_1 = p25;
        } else {
            v26_1 = 0;
        }
        this(p14, v1_2, v3_0, v4_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v2, v26_1);
        return;
    }

    public static synthetic com.yunke.module_api.bean.SpeakerItem copy$default(com.yunke.module_api.bean.SpeakerItem p0, String p1, String p2, boolean p3, String p4, String p5, Integer p6, String p7, String p8, String p9, String p10, String p11, Boolean p12, int p13, Object p14)
    {
        if ((p13 & 1) != 0) {
            p1 = p0.voiceKey;
        }
        if ((p13 & 2) != 0) {
            p2 = p0.voiceValue;
        }
        if ((p13 & 4) != 0) {
            p3 = p0.isSys;
        }
        if ((p13 & 8) != 0) {
            p4 = p0.audioUrl;
        }
        if ((p13 & 16) != 0) {
            p5 = p0.audioText;
        }
        if ((p13 & 32) != 0) {
            p6 = p0.voiceType;
        }
        if ((p13 & 64) != 0) {
            p7 = p0.voiceId;
        }
        if ((p13 & 128) != 0) {
            p8 = p0.voiceName;
        }
        if ((p13 & 256) != 0) {
            p9 = p0.trainVersion;
        }
        if ((p13 & 512) != 0) {
            p10 = p0.iconUrl;
        }
        if ((p13 & 1024) != 0) {
            p11 = p0.remark;
        }
        if ((p13 & 2048) != 0) {
            p12 = p0.pendingClone;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    public final String component1()
    {
        return this.voiceKey;
    }

    public final String component10()
    {
        return this.iconUrl;
    }

    public final String component11()
    {
        return this.remark;
    }

    public final Boolean component12()
    {
        return this.pendingClone;
    }

    public final String component2()
    {
        return this.voiceValue;
    }

    public final boolean component3()
    {
        return this.isSys;
    }

    public final String component4()
    {
        return this.audioUrl;
    }

    public final String component5()
    {
        return this.audioText;
    }

    public final Integer component6()
    {
        return this.voiceType;
    }

    public final String component7()
    {
        return this.voiceId;
    }

    public final String component8()
    {
        return this.voiceName;
    }

    public final String component9()
    {
        return this.trainVersion;
    }

    public final com.yunke.module_api.bean.SpeakerItem copy(String p1, String p2, boolean p3, String p4, String p5, Integer p6, String p7, String p8, String p9, String p10, String p11, Boolean p12)
    {
        p1.getClass();
        p2.getClass();
        p7.getClass();
        p8.getClass();
        return new com.yunke.module_api.bean.SpeakerItem(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.SpeakerItem)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceKey, ((com.yunke.module_api.bean.SpeakerItem) p5).voiceKey)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceValue, ((com.yunke.module_api.bean.SpeakerItem) p5).voiceValue)) {
                        if (this.isSys == ((com.yunke.module_api.bean.SpeakerItem) p5).isSys) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.audioUrl, ((com.yunke.module_api.bean.SpeakerItem) p5).audioUrl)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.audioText, ((com.yunke.module_api.bean.SpeakerItem) p5).audioText)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceType, ((com.yunke.module_api.bean.SpeakerItem) p5).voiceType)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceId, ((com.yunke.module_api.bean.SpeakerItem) p5).voiceId)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceName, ((com.yunke.module_api.bean.SpeakerItem) p5).voiceName)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.trainVersion, ((com.yunke.module_api.bean.SpeakerItem) p5).trainVersion)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.iconUrl, ((com.yunke.module_api.bean.SpeakerItem) p5).iconUrl)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.remark, ((com.yunke.module_api.bean.SpeakerItem) p5).remark)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.pendingClone, ((com.yunke.module_api.bean.SpeakerItem) p5).pendingClone)) {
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

    public final String getAudioText()
    {
        return this.audioText;
    }

    public final String getAudioUrl()
    {
        return this.audioUrl;
    }

    public final Integer getAvailableTrainingTimes()
    {
        return this.availableTrainingTimes;
    }

    public final String getIconUrl()
    {
        return this.iconUrl;
    }

    public final Boolean getPendingClone()
    {
        return this.pendingClone;
    }

    public final String getRemark()
    {
        return this.remark;
    }

    public final String getScVersion()
    {
        return this.scVersion;
    }

    public final String getTrainVersion()
    {
        return this.trainVersion;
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

    public final Integer getVoiceType()
    {
        return this.voiceType;
    }

    public final String getVoiceValue()
    {
        return this.voiceValue;
    }

    public int hashCode()
    {
        int v2_1;
        int v0_1 = qq0.c(ax3.b((this.voiceKey.hashCode() * 31), 31, this.voiceValue), 31, this.isSys);
        int v2_0 = this.audioUrl;
        int v3 = 0;
        if (v2_0 != 0) {
            v2_1 = v2_0.hashCode();
        } else {
            v2_1 = 0;
        }
        int v2_3;
        int v0_3 = ((v0_1 + v2_1) * 31);
        int v2_2 = this.audioText;
        if (v2_2 != 0) {
            v2_3 = v2_2.hashCode();
        } else {
            v2_3 = 0;
        }
        int v2_5;
        int v0_6 = ((v0_3 + v2_3) * 31);
        int v2_4 = this.voiceType;
        if (v2_4 != 0) {
            v2_5 = v2_4.hashCode();
        } else {
            v2_5 = 0;
        }
        int v2_9;
        int v0_10 = ax3.b(ax3.b(((v0_6 + v2_5) * 31), 31, this.voiceId), 31, this.voiceName);
        int v2_8 = this.trainVersion;
        if (v2_8 != 0) {
            v2_9 = v2_8.hashCode();
        } else {
            v2_9 = 0;
        }
        int v2_11;
        int v0_13 = ((v0_10 + v2_9) * 31);
        int v2_10 = this.iconUrl;
        if (v2_10 != 0) {
            v2_11 = v2_10.hashCode();
        } else {
            v2_11 = 0;
        }
        int v2_14;
        int v0_15 = ((v0_13 + v2_11) * 31);
        int v2_13 = this.remark;
        if (v2_13 != 0) {
            v2_14 = v2_13.hashCode();
        } else {
            v2_14 = 0;
        }
        int v0_17 = ((v0_15 + v2_14) * 31);
        Boolean v4_1 = this.pendingClone;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_17 + v3);
    }

    public final boolean isSys()
    {
        return this.isSys;
    }

    public final void setAvailableTrainingTimes(Integer p1)
    {
        this.availableTrainingTimes = p1;
        return;
    }

    public final void setIconUrl(String p1)
    {
        this.iconUrl = p1;
        return;
    }

    public final void setRemark(String p1)
    {
        this.remark = p1;
        return;
    }

    public final void setScVersion(String p1)
    {
        p1.getClass();
        this.scVersion = p1;
        return;
    }

    public final void setSys(boolean p1)
    {
        this.isSys = p1;
        return;
    }

    public final void setTrainVersion(String p1)
    {
        this.trainVersion = p1;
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
        p1.getClass();
        this.voiceKey = p1;
        return;
    }

    public final void setVoiceName(String p1)
    {
        p1.getClass();
        this.voiceName = p1;
        return;
    }

    public final void setVoiceValue(String p1)
    {
        p1.getClass();
        this.voiceValue = p1;
        return;
    }

    public String toString()
    {
        String v2_0 = this.isSys;
        String v3 = this.audioUrl;
        String v4 = this.audioText;
        Integer v5 = this.voiceType;
        String v6 = this.voiceId;
        String v7 = this.voiceName;
        String v8 = this.trainVersion;
        String v9 = this.iconUrl;
        String v10 = this.remark;
        String v14_1 = this.pendingClone;
        StringBuilder v0_1 = qq0.m("SpeakerItem(voiceKey=", this.voiceKey, ", voiceValue=", this.voiceValue, ", isSys=");
        v0_1.append(v2_0);
        v0_1.append(", audioUrl=");
        v0_1.append(v3);
        v0_1.append(", audioText=");
        qq0.w(v0_1, v4, ", voiceType=", v5, ", voiceId=");
        qq0.x(v0_1, v6, ", voiceName=", v7, ", trainVersion=");
        qq0.x(v0_1, v8, ", iconUrl=", v9, ", remark=");
        v0_1.append(v10);
        v0_1.append(", pendingClone=");
        v0_1.append(v14_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
