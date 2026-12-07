package com.yunke.module_api.bean;
public final class GeneralConfigBean implements java.io.Serializable {
    public static final com.yunke.module_api.bean.GeneralConfigBean$Companion Companion;
    private String aiAmbientSoundType;
    private String aiStartDelaySec;
    private String callInAI;
    private String callOutAI;
    private String dialTime;
    private String enableAiAmbientSound;
    private String inDatePeriod;
    private String isOpenInHolidays;
    private String isOpenInTakeOver;
    private String isOpenOutHolidays;
    private String isOpenOutTakeOver;
    private String isRecordExternalSound;
    private String noiseReductionLevel;
    private String outDatePeriod;
    private String outgoingNoAnswerTimeout;

    static GeneralConfigBean()
    {
        com.yunke.module_api.bean.GeneralConfigBean.Companion = new com.yunke.module_api.bean.GeneralConfigBean$Companion(0);
        return;
    }

    public GeneralConfigBean()
    {
        this(0, 0, 3, 0);
        return;
    }

    public GeneralConfigBean(String p2, String p3)
    {
        p2.getClass();
        p3.getClass();
        this.callOutAI = p2;
        this.callInAI = p3;
        this.inDatePeriod = "[]";
        this.outDatePeriod = "[]";
        this.isOpenInHolidays = "false";
        this.isOpenOutHolidays = "false";
        this.isOpenOutTakeOver = "true";
        this.isOpenInTakeOver = "false";
        this.dialTime = "5";
        this.outgoingNoAnswerTimeout = "0";
        this.aiStartDelaySec = "0";
        this.isRecordExternalSound = "false";
        this.enableAiAmbientSound = "true";
        this.aiAmbientSoundType = "office";
        this.noiseReductionLevel = "8";
        return;
    }

    public synthetic GeneralConfigBean(String p1, String p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = "true";
        }
        if ((p3 & 2) != 0) {
            p2 = "false";
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.module_api.bean.GeneralConfigBean copy$default(com.yunke.module_api.bean.GeneralConfigBean p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.callOutAI;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.callInAI;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.callOutAI;
    }

    public final String component2()
    {
        return this.callInAI;
    }

    public final com.yunke.module_api.bean.GeneralConfigBean copy(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this = new com.yunke.module_api.bean.GeneralConfigBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.GeneralConfigBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.callOutAI, ((com.yunke.module_api.bean.GeneralConfigBean) p5).callOutAI)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.callInAI, ((com.yunke.module_api.bean.GeneralConfigBean) p5).callInAI)) {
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

    public final String getAiAmbientSoundType()
    {
        return this.aiAmbientSoundType;
    }

    public final String getAiStartDelaySec()
    {
        return this.aiStartDelaySec;
    }

    public final String getCallInAI()
    {
        return this.callInAI;
    }

    public final String getCallOutAI()
    {
        return this.callOutAI;
    }

    public final String getDialTime()
    {
        return this.dialTime;
    }

    public final String getEnableAiAmbientSound()
    {
        return this.enableAiAmbientSound;
    }

    public final String getInDatePeriod()
    {
        return this.inDatePeriod;
    }

    public final String getNoiseReductionLevel()
    {
        return this.noiseReductionLevel;
    }

    public final String getOutDatePeriod()
    {
        return this.outDatePeriod;
    }

    public final String getOutgoingNoAnswerTimeout()
    {
        return this.outgoingNoAnswerTimeout;
    }

    public int hashCode()
    {
        return (this.callInAI.hashCode() + (this.callOutAI.hashCode() * 31));
    }

    public final String isOpenInHolidays()
    {
        return this.isOpenInHolidays;
    }

    public final String isOpenInTakeOver()
    {
        return this.isOpenInTakeOver;
    }

    public final String isOpenOutHolidays()
    {
        return this.isOpenOutHolidays;
    }

    public final String isOpenOutTakeOver()
    {
        return this.isOpenOutTakeOver;
    }

    public final String isRecordExternalSound()
    {
        return this.isRecordExternalSound;
    }

    public final void setAiAmbientSoundType(String p1)
    {
        p1.getClass();
        this.aiAmbientSoundType = p1;
        return;
    }

    public final void setAiStartDelaySec(String p1)
    {
        p1.getClass();
        this.aiStartDelaySec = p1;
        return;
    }

    public final void setCallInAI(String p1)
    {
        p1.getClass();
        this.callInAI = p1;
        return;
    }

    public final void setCallOutAI(String p1)
    {
        p1.getClass();
        this.callOutAI = p1;
        return;
    }

    public final void setDialTime(String p1)
    {
        p1.getClass();
        this.dialTime = p1;
        return;
    }

    public final void setEnableAiAmbientSound(String p1)
    {
        p1.getClass();
        this.enableAiAmbientSound = p1;
        return;
    }

    public final void setInDatePeriod(String p1)
    {
        p1.getClass();
        this.inDatePeriod = p1;
        return;
    }

    public final void setNoiseReductionLevel(String p1)
    {
        p1.getClass();
        this.noiseReductionLevel = p1;
        return;
    }

    public final void setOpenInHolidays(String p1)
    {
        p1.getClass();
        this.isOpenInHolidays = p1;
        return;
    }

    public final void setOpenInTakeOver(String p1)
    {
        p1.getClass();
        this.isOpenInTakeOver = p1;
        return;
    }

    public final void setOpenOutHolidays(String p1)
    {
        p1.getClass();
        this.isOpenOutHolidays = p1;
        return;
    }

    public final void setOpenOutTakeOver(String p1)
    {
        p1.getClass();
        this.isOpenOutTakeOver = p1;
        return;
    }

    public final void setOutDatePeriod(String p1)
    {
        p1.getClass();
        this.outDatePeriod = p1;
        return;
    }

    public final void setOutgoingNoAnswerTimeout(String p1)
    {
        p1.getClass();
        this.outgoingNoAnswerTimeout = p1;
        return;
    }

    public final void setRecordExternalSound(String p1)
    {
        p1.getClass();
        this.isRecordExternalSound = p1;
        return;
    }

    public String toString()
    {
        return s12.k("GeneralConfigBean(callOutAI=", this.callOutAI, ", callInAI=", this.callInAI, ")");
    }
}
