package com.yunke.module_api.bean;
public final class CommonConfigBean implements java.io.Serializable {
    public static final com.yunke.module_api.bean.CommonConfigBean$Companion Companion = None;
    public static final String DEFAULT_TIMEOUT_HANGUP_SCRIPT = "您好，我有事先挂电话了，后续再联系您！";
    private boolean ambientSound;
    private String ambientSoundPreset;
    private boolean appBackgroundEnabled;
    private int maxCallDuration;
    private int noiseReductionLevel;
    private boolean recognizeUnconnectedReason;
    private boolean recordExternalSound;
    private String timeoutHangupScript;

    static CommonConfigBean()
    {
        com.yunke.module_api.bean.CommonConfigBean.Companion = new com.yunke.module_api.bean.CommonConfigBean$Companion(0);
        return;
    }

    public CommonConfigBean()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
        return;
    }

    public CommonConfigBean(boolean p1, boolean p2, int p3, String p4, int p5, boolean p6, String p7, boolean p8)
    {
        p4.getClass();
        p7.getClass();
        this.recordExternalSound = p1;
        this.ambientSound = p2;
        this.noiseReductionLevel = p3;
        this.ambientSoundPreset = p4;
        this.maxCallDuration = p5;
        this.recognizeUnconnectedReason = p6;
        this.timeoutHangupScript = p7;
        this.appBackgroundEnabled = p8;
        return;
    }

    public synthetic CommonConfigBean(boolean p2, boolean p3, int p4, String p5, int p6, boolean p7, String p8, boolean p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 1) != 0) {
            p2 = 0;
        }
        if ((p10 & 2) != 0) {
            p3 = 1;
        }
        if ((p10 & 4) != 0) {
            p4 = 8;
        }
        if ((p10 & 8) != 0) {
            p5 = "office";
        }
        if ((p10 & 16) != 0) {
            p6 = 1800;
        }
        if ((p10 & 32) != 0) {
            p7 = 0;
        }
        if ((p10 & 64) != 0) {
            p8 = "您好，我有事先挂电话了，后续再联系您！";
        }
        if ((p10 & 128) != 0) {
            p9 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public static synthetic com.yunke.module_api.bean.CommonConfigBean copy$default(com.yunke.module_api.bean.CommonConfigBean p0, boolean p1, boolean p2, int p3, String p4, int p5, boolean p6, String p7, boolean p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.recordExternalSound;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.ambientSound;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.noiseReductionLevel;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.ambientSoundPreset;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.maxCallDuration;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.recognizeUnconnectedReason;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.timeoutHangupScript;
        }
        if ((p9 & 128) != 0) {
            p8 = p0.appBackgroundEnabled;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public final boolean component1()
    {
        return this.recordExternalSound;
    }

    public final boolean component2()
    {
        return this.ambientSound;
    }

    public final int component3()
    {
        return this.noiseReductionLevel;
    }

    public final String component4()
    {
        return this.ambientSoundPreset;
    }

    public final int component5()
    {
        return this.maxCallDuration;
    }

    public final boolean component6()
    {
        return this.recognizeUnconnectedReason;
    }

    public final String component7()
    {
        return this.timeoutHangupScript;
    }

    public final boolean component8()
    {
        return this.appBackgroundEnabled;
    }

    public final com.yunke.module_api.bean.CommonConfigBean copy(boolean p1, boolean p2, int p3, String p4, int p5, boolean p6, String p7, boolean p8)
    {
        p4.getClass();
        p7.getClass();
        return new com.yunke.module_api.bean.CommonConfigBean(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.CommonConfigBean)) {
                if (this.recordExternalSound == ((com.yunke.module_api.bean.CommonConfigBean) p5).recordExternalSound) {
                    if (this.ambientSound == ((com.yunke.module_api.bean.CommonConfigBean) p5).ambientSound) {
                        if (this.noiseReductionLevel == ((com.yunke.module_api.bean.CommonConfigBean) p5).noiseReductionLevel) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.ambientSoundPreset, ((com.yunke.module_api.bean.CommonConfigBean) p5).ambientSoundPreset)) {
                                if (this.maxCallDuration == ((com.yunke.module_api.bean.CommonConfigBean) p5).maxCallDuration) {
                                    if (this.recognizeUnconnectedReason == ((com.yunke.module_api.bean.CommonConfigBean) p5).recognizeUnconnectedReason) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.timeoutHangupScript, ((com.yunke.module_api.bean.CommonConfigBean) p5).timeoutHangupScript)) {
                                            if (this.appBackgroundEnabled == ((com.yunke.module_api.bean.CommonConfigBean) p5).appBackgroundEnabled) {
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

    public final boolean getAmbientSound()
    {
        return this.ambientSound;
    }

    public final String getAmbientSoundPreset()
    {
        return this.ambientSoundPreset;
    }

    public final boolean getAppBackgroundEnabled()
    {
        return this.appBackgroundEnabled;
    }

    public final int getMaxCallDuration()
    {
        return this.maxCallDuration;
    }

    public final int getNoiseReductionLevel()
    {
        return this.noiseReductionLevel;
    }

    public final boolean getRecognizeUnconnectedReason()
    {
        return this.recognizeUnconnectedReason;
    }

    public final boolean getRecordExternalSound()
    {
        return this.recordExternalSound;
    }

    public final String getTimeoutHangupScript()
    {
        return this.timeoutHangupScript;
    }

    public int hashCode()
    {
        return (Boolean.hashCode(this.appBackgroundEnabled) + ax3.b(qq0.c(s12.c(this.maxCallDuration, ax3.b(s12.c(this.noiseReductionLevel, qq0.c((Boolean.hashCode(this.recordExternalSound) * 31), 31, this.ambientSound), 31), 31, this.ambientSoundPreset), 31), 31, this.recognizeUnconnectedReason), 31, this.timeoutHangupScript));
    }

    public final void setAmbientSound(boolean p1)
    {
        this.ambientSound = p1;
        return;
    }

    public final void setAmbientSoundPreset(String p1)
    {
        p1.getClass();
        this.ambientSoundPreset = p1;
        return;
    }

    public final void setAppBackgroundEnabled(boolean p1)
    {
        this.appBackgroundEnabled = p1;
        return;
    }

    public final void setMaxCallDuration(int p1)
    {
        this.maxCallDuration = p1;
        return;
    }

    public final void setNoiseReductionLevel(int p1)
    {
        this.noiseReductionLevel = p1;
        return;
    }

    public final void setRecognizeUnconnectedReason(boolean p1)
    {
        this.recognizeUnconnectedReason = p1;
        return;
    }

    public final void setRecordExternalSound(boolean p1)
    {
        this.recordExternalSound = p1;
        return;
    }

    public final void setTimeoutHangupScript(String p1)
    {
        p1.getClass();
        this.timeoutHangupScript = p1;
        return;
    }

    public String toString()
    {
        int v2 = this.noiseReductionLevel;
        String v3 = this.ambientSoundPreset;
        int v4 = this.maxCallDuration;
        boolean v5 = this.recognizeUnconnectedReason;
        String v6 = this.timeoutHangupScript;
        String v10_3 = this.appBackgroundEnabled;
        StringBuilder v0_1 = s12.o("CommonConfigBean(recordExternalSound=", this.recordExternalSound, ", ambientSound=", this.ambientSound, ", noiseReductionLevel=");
        qq0.t(v0_1, v2, ", ambientSoundPreset=", v3, ", maxCallDuration=");
        v0_1.append(v4);
        v0_1.append(", recognizeUnconnectedReason=");
        v0_1.append(v5);
        v0_1.append(", timeoutHangupScript=");
        v0_1.append(v6);
        v0_1.append(", appBackgroundEnabled=");
        v0_1.append(v10_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}
